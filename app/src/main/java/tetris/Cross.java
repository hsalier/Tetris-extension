package tetris;

import ch.aplu.jgamegrid.Location;

public class Cross extends NonRotatablePiece {

    Cross(TetrisBoard board) {
        super(board, BlockPieces.CROSS);

        // Only 1 rotation state, 3 blocks
        rotationLocation = new Location[5][1];
        relativeHighlightLocations = new Location[3][3];
        absoluteHighlightLocations = new Location[3][3];

        // Plus/cross shape
        rotationLocation[0][0] = new Location(0, 0); // top left
        rotationLocation[1][0] = new Location(2, 0); // top right
        rotationLocation[2][0] = new Location(1, 1); // centre
        rotationLocation[3][0] = new Location(0, 2); // bottom left
        rotationLocation[4][0] = new Location(2, 2); // bottom right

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