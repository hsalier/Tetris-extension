package tetris;

import ch.aplu.jgamegrid.Location;

public class Slash extends NonRotatablePiece {

    Slash(TetrisBoard board) {
        super(board, BlockPieces.SLASH);

        // Only 1 rotation state, 3 blocks
        rotationLocation = new Location[3][1];
        relativeHighlightLocations = new Location[3][3];
        absoluteHighlightLocations = new Location[3][3];

        // Diagonal from top right to bottom left
        rotationLocation[0][0] = new Location(2, 0);
        rotationLocation[1][0] = new Location(1, 1);
        rotationLocation[2][0] = new Location(0, 2);

        for (int i = 0; i < rotationLocation.length; i++)
            blocks.add(new TetroBlock(blockPiece.getBlockIndex(), rotationLocation[i]));

        // 3x3 bounding box
        for (int row = 0; row < 3; row++)
            for (int col = 0; col < 3; col++) {
                relativeHighlightLocations[col][row] = new Location(col, row);
            }
    }

    @Override
    public boolean isRotatable() { return false; }
}
