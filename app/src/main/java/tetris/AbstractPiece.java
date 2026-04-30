package tetris;
import ch.aplu.jgamegrid.*;

import java.util.ArrayList;

//Abstract class where the different pieces can inherit for to reduce repeated code
abstract class AbstractPiece extends Actor {
    //this may have to be unique to each piece
    protected BlockPieces blockPiece;
    protected Location[][] rotationLocation;
    protected Location[][] relativeHighlightLocations;
    protected Location[][] absoluteHighlightLocations;

    protected TetrisBoard board;
    protected boolean isStarting;
    protected int rotationId;
    protected int fallspeed;
    protected int nb;
    protected ArrayList<TetroBlock> blocks;
    protected String autoBlockMove = "";
    protected int autoBlockIndex = 0;

    //constructor to be instantiated in subclasses
    AbstractPiece(TetrisBoard board, BlockPieces blockPiece){
        super();
        this.board = board;
        this.blockPiece = blockPiece;
        this.isStarting = true;
        this.rotationId = 0;
        this.fallspeed = 1; //1 = 'normal' speed
        this.nb=0;
        this.blocks = new ArrayList<TetroBlock>();
        this.autoBlockMove = "";
        this.autoBlockIndex = 0;
    }

    public BlockPieces getBlockPiece() {
        return blockPiece;
    }

    public String toString() {
        return "Block: " + blockPiece.getBlockName() + ". Location: " + getX() + "-" + getY() + ". Rotation: " + rotationId;
    }

    public void setAutoBlockMove(String autoBlockMove) {
        this.autoBlockMove = autoBlockMove;
    }

    /**
     * The game is called in a run loop, this method for a block is called every 1/30 seconds as the starting point
     */
    public void act() {
        if (isStarting) {
            //**change tetroblock shouldn't be here maybe
            for (TetroBlock a : blocks) {
                Location loc =
                        new Location(getX() + a.getRelativeLocation(0).x, getY() + a.getRelativeLocation(0).y);
                gameGrid.addActor(a, loc);
            }
            highlightLocation(true);
            isStarting = false;
            nb = 0;
        } else if (canAutoPlay()) {
            autoMove();
        } else {
            setDirection(90);
            if(nb == 1){
                board.prepNextBlock();
            }
            //fall speed
            for (int i = 0; i < fallspeed; i++){
                if (!advance()) {
                    if(i == 0){
                        if(nb == 0){
                            board.gameOver();
                        }else{
                            setActEnabled(false);
                            board.onBlockLanded();
                        }
                    }
                    break;
                }
            }
            nb++;
        }

        if (nb == 4) {
            highlightLocation(false);
        }
    }

    /**
     * Turn on and off highlight to show the surrounding rectangle of a block
     * @param isHighlight turn on or off the highlight
     */
    //add this
    protected void highlightLocation(boolean isHighlight) {
        for (int i = 0; i < relativeHighlightLocations.length; i++) {
            for (int j = 0; j < relativeHighlightLocations[i].length; j++) {
                if (isHighlight) {
                    Location highlightLocation = relativeHighlightLocations[i][j];
                    Location location = new Location(getX() + highlightLocation.getX(), getY() + highlightLocation.getY());
                    absoluteHighlightLocations[i][j] = location;
                }
                board.highlightLocations(absoluteHighlightLocations[i][j], isHighlight);
            }
        }
    }

    /**
     * Based on the input in the properties file, the block can move automatically
     */
    protected void autoMove() {
        String moveString = autoBlockMove.substring(autoBlockIndex, autoBlockIndex + 1);
        switch (moveString) {
            case "L":
                left();
                break;
            case "R":
                right();
                break;
            case "T":
                rotate();
                break;
            default:
                break;
        }

        autoBlockIndex++;
    }

    /**
     * Check if the block can be played automatically based on the properties file
     */
    protected boolean canAutoPlay() {
        if (autoBlockMove != null && !autoBlockMove.equals("")) {
            if (autoBlockMove.length() > autoBlockIndex) {
                return true;
            } else {
                return false;
            }
        } else {
            return false;
        }
    }

    void display(GameGrid gg, Location location) {
        for (TetroBlock a : blocks) {
            Location loc =
                    new Location(location.x + a.getRelativeLocation(0).x, location.y + a.getRelativeLocation(0).y);
            gg.addActor(a, loc);
        }
    }

    // Actual actions on the block: move the block left, right, drop and rotate the block
    void left() {
        if (isStarting)
            return;
        setDirection(180);
        advance();
    }

    void right() {
        if (isStarting)
            return;
        setDirection(0);
        advance();
    }

    public boolean isRotatable() {
        return true;
    }

    void rotate() {
        if (isStarting || !isRotatable()) {
            return;
        }

        int oldRotationId = rotationId; // Save it
        rotationId = (rotationId + 1) % rotationLocation[0].length;

        if (canRotate(rotationId)) {
            for (TetroBlock a : blocks) {
                Location loc = new Location(getX() + a.getRelativeLocation(rotationId).x,
                                            getY() + a.getRelativeLocation(rotationId).y);
                a.setLocation(loc);
            }
        } else {
            rotationId = oldRotationId; // Restore
        }
    }

    void drop() {
        if (isStarting)
            return;
        board.speedup();
    }

    private boolean canRotate(int rotationId) {
        // Check for every rotated tetroBlock within the tetrisBlock
        for (TetroBlock a : blocks) {
            int locationX = getX() + a.getRelativeLocation(rotationId).x;
            int locationY = getY() + a.getRelativeLocation(rotationId).y;
            Location loc = new Location(locationX, locationY);
            TetroBlock block =
                    (TetroBlock) (gameGrid.getOneActorAt(loc, TetroBlock.class));

            if (!board.isInsideBoundary(loc)) {
                // outside the grid boundary
                return false;
            }
            if (blocks.contains(block)) {
                // in same tetrisBlock->skip
                continue;
            }
            if (block != null) {
                // Another tetroBlock->not permitted
                return false;
            }
        }
        return true;
    }

    private boolean advance() {
        boolean canMove = false;
        for (TetroBlock a : blocks) {
            if (!a.isRemoved()) {
                canMove = true;
            }
        }
        for (TetroBlock a : blocks) {
            if (a.isRemoved())
                continue;
            if (!gameGrid.isInGrid(a.getNextMoveLocation())) {
                canMove = false;
                break;
            }
        }

        for (TetroBlock a : blocks) {
            if (a.isRemoved())
                continue;
            TetroBlock block =
                    (TetroBlock) (gameGrid.getOneActorAt(a.getNextMoveLocation(),
                            TetroBlock.class));
            if (block != null && !blocks.contains(block)) {
                canMove = false;
                break;
            }
        }

        if (canMove) {
            move();
            return true;
        }
        return false;
    }

    @Override
    public void setDirection(double dir) {
        super.setDirection(dir);
        for (TetroBlock a : blocks)
            a.setDirection(dir);
    }

    public void setFallspeed(int speed){
        this.fallspeed = speed;
    }
    @Override
    public void move() {
        if (isRemoved())
            return;
        super.move();
        for (TetroBlock a : blocks) {
            if (a.isRemoved())
                break;
            a.move();
        }
    }

    @Override
    public void removeSelf() {
        super.removeSelf();
        for (TetroBlock a : blocks)
            a.removeSelf();
    }
}
