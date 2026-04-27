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

        int rnd = random.nextInt(7);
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
        AbstractPiece t = null;
        BlockPieces randomBlockPiece = getNextBlock();
        switch (randomBlockPiece) {
            case BlockPieces.I:
                t = new I(board);
                if (isAuto) {
                    ((I) t).setAutoBlockMove(currentBlockMove);
                }

                I previewI = new I(board);
                previewI.display(previewGrid, new Location(2, 1));
                blockPreview = previewI;
                break;
            case BlockPieces.J:
                t = new J(board);
                if (isAuto) {
                    ((J) t).setAutoBlockMove(currentBlockMove);
                }
                J previewJ = new J(board);
                previewJ.display(previewGrid, new Location(2, 1));
                blockPreview = previewJ;
                break;
            case BlockPieces.L:
                t = new L(board);
                if (isAuto) {
                    ((L) t).setAutoBlockMove(currentBlockMove);
                }
                L previewL = new L(board);
                previewL.display(previewGrid, new Location(2, 1));
                blockPreview = previewL;
                break;
            case BlockPieces.O:
                t = new O(board);
                if (isAuto) {
                    ((O) t).setAutoBlockMove(currentBlockMove);
                }
                O previewO = new O(board);
                previewO.display(previewGrid, new Location(2, 1));
                blockPreview = previewO;
                break;
            case BlockPieces.S:
                t = new S(board);
                if (isAuto) {
                    ((S) t).setAutoBlockMove(currentBlockMove);
                }
                S previewS = new S(board);
                previewS.display(previewGrid, new Location(2, 1));
                blockPreview = previewS;
                break;
            case BlockPieces.T:
                t = new T(board);
                if (isAuto) {
                    ((T) t).setAutoBlockMove(currentBlockMove);
                }
                T previewT = new T(board);
                previewT.display(previewGrid, new Location(2, 1));
                blockPreview = previewT;
                break;
            case BlockPieces.Z:
                t = new Z(board);
                if (isAuto) {
                    ((Z) t).setAutoBlockMove(currentBlockMove);
                }
                Z previewZ = new Z(board);
                previewZ.display(previewGrid, new Location(2, 1));
                blockPreview = previewZ;
                break;
        }
        return t;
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
