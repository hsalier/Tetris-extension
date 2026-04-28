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
    private int blockPieceIndex;
    private String[] blockActions;
    private int blockActionIndex;
    private Actor blockPreview;


    public BlockFactory(Properties properties, TetrisBoard board, GameGrid previewGrid) {
            this.board = board;
            this.previewGrid = previewGrid;
            this.isAuto = Boolean.parseBoolean(properties.getProperty("isAuto"));

            this.random = new Random(30006);

            String blockActionProperty = properties.getProperty("actions", "");
            this.blockActions = blockActionProperty.split(",");

            String blockPieceProperty = properties.getProperty("pieces", "");
            this.blockPieces = blockPieceProperty.split(",");

            this.blockActionIndex = 0;
            this.blockPieceIndex = 0;
            this.blockPreview = null;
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

        int rnd = random.nextInt(BlockPieces.values().length);
        return BlockPieces.values()[rnd];
    }

    /**
     * create a block and assign to a preview mode
     */
    AbstractPiece createRandomTetrisBlock() {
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

        AbstractPiece preview = instantiatePiece(piece);
        preview.display(previewGrid, new Location(2, 1));
        blockPreview = preview;

        return t;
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
        if (blockPreview != null) {
            blockPreview.removeSelf();
            blockPreview = null;
        }
    }
}
