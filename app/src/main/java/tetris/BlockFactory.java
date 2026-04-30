package tetris;

import ch.aplu.jgamegrid.Actor;
import ch.aplu.jgamegrid.GameGrid;
import ch.aplu.jgamegrid.Location;

import java.util.Properties;
import java.util.Random;

public class BlockFactory {

    private TetrisBoard board;
    private GameGrid previewGrid;
    private boolean isAuto;

    private Random random;
    private String[] blockPieces;
    private String[] blockActions;
    private int blockPieceIndex;
    private int blockActionIndex;
    private Actor blockPreview;
    private boolean feat1Active;

    private boolean feat2Active;
    private Location[] spawnLocs;
    private int[] spawnSpeeds;
    private int spawnLocIndex;
    private int spawnSpeedsIndex;

    public BlockFactory(Properties properties, TetrisBoard board, GameGrid previewGrid) {
            this.board = board;
            this.previewGrid = previewGrid;
            this.isAuto = Boolean.parseBoolean(properties.getProperty("isAuto"));

            /* makes it so only og7 show when feature1 is inactive */
            this.feat1Active = "active".equals(properties.getProperty("features.1", "inactive"));
            this.feat2Active = "active".equals(properties.getProperty("features.2", "inactive"));
            this.random = new Random(30006);

            String blockActionProperty = properties.getProperty("actions", "");
            this.blockActions = blockActionProperty.split(",");
            String blockPieceProperty = properties.getProperty("pieces", "");
            this.blockPieces = blockPieceProperty.split(",");

            this.blockActionIndex = 0;
            this.blockPieceIndex = 0;
            this.blockPreview = null;

            /* populate spawn loc and speed for feat 2 */
            String locationProp = properties.getProperty("locations", "");
            //parse string into locations
            if(!locationProp.isEmpty()){
                String[] locParts = locationProp.split(";");
                spawnLocs = new Location[locParts.length];
                //populate spawnLocs
                for(int i=0; i<locParts.length; i++){
                    String[] coords = locParts[i].split("-");
                    spawnLocs[i] = new Location(Integer.parseInt(coords[0]), Integer.parseInt(coords[1]));
                }
            }else{
                spawnLocs = new Location[0];
            }

            /* speeed parsgin null */
            String speedProp = properties.getProperty("speed", "");
            if(!speedProp.isEmpty()){
                String[] speedParts = speedProp.split(",");
                this.spawnSpeeds = new int[speedParts.length];
                for(int i=0; i<speedParts.length; i++){
                    this.spawnSpeeds[i] = Integer.parseInt(speedParts[i]);
                }
            }else{
                this.spawnSpeeds = new int[0];
            }

            this.spawnLocIndex = 0;
            this.spawnSpeedsIndex = 0;
    }

    /**
     * Get the next block. If there is a value in the properties file,
     *  getting the next available block in the list, otherwise getting a random block
     * @return BlockPieces
     */
    private BlockPieces getNextBlock() {
        if (blockPieceIndex < blockPieces.length) {
            BlockPieces piece = BlockPieces.getBlockPiece(blockPieces[blockPieceIndex++]);
            return piece;
        }
        /* sets upper-bound for piece selection, if feat1 not active only 0-6*/
        int max = feat1Active ? BlockPieces.values().length : 7;
        int rnd = random.nextInt(max);
        return BlockPieces.values()[rnd];
    }

    /**
     * create a block and assign to a preview mode
     */
    //returns piece type, spawn location and spwan speed of piece
    SpawnInfo createRandomTetrisBlock() {
        if (blockPreview != null)
            blockPreview.removeSelf();

        // If the game is in auto test mode, then the block will be moved according to the blockActions
        String currentBlockMove = "";
        if (blockActions.length > blockActionIndex) {
            currentBlockMove = blockActions[blockActionIndex];
        }
        blockActionIndex++;

        BlockPieces piece = getNextBlock();
        AbstractPiece t = instantiatePiece(piece);

        if (isAuto) {
            t.setAutoBlockMove(currentBlockMove);
        }

        //determine spawn locatin of piece
        Location spawnLocation;
        if(feat2Active && spawnLocIndex < spawnLocs.length){
            spawnLocation = spawnLocs[spawnLocIndex];
            spawnLocIndex++;
        }else{
            //default spawn location if feat2 not active
            spawnLocation = new Location(6,0);
        }

        //determine speed
        int speed = 1; //1='normal' speed
        if(feat2Active && spawnSpeedsIndex < spawnSpeeds.length){
            speed = spawnSpeeds[spawnSpeedsIndex];
            spawnSpeedsIndex++;
        }

        AbstractPiece preview = instantiatePiece(piece);
        preview.display(previewGrid, new Location(2, 1));
        blockPreview = preview;

        return new SpawnInfo(t, spawnLocation, speed);
    }

    private AbstractPiece instantiatePiece(BlockPieces piece) {
        return switch (piece) {
            case I -> new I(board);
            case J -> new J(board);
            case L -> new L(board);
            case O -> new O(board);
            case S -> new S(board);
            case T -> new T(board);
            case Z -> new Z(board);
            case CROSS -> new Cross(board);
            case PLUS -> new Plus(board);
            case SLASH -> new Slash(board);
        };
    }

    public void reset() {
        blockActionIndex = 0;
        blockPieceIndex = 0;
        spawnLocIndex = 0;
        spawnSpeedsIndex = 0;
        if (blockPreview != null) {
            blockPreview.removeSelf();
            blockPreview = null;
        }
    }
}
