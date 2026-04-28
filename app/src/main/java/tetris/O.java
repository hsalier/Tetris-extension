// O.java
package tetris;

import ch.aplu.jgamegrid.*;

import java.util.ArrayList;

class O extends AbstractPiece {
    O(TetrisBoard board) {
        super(board, BlockPieces.O);

        rotationLocation = new Location[4][1];
        relativeHighlightLocations = new Location[2][2];
        absoluteHighlightLocations = new Location[2][2];

        // rotationId 0
        rotationLocation[0][0] = new Location(new Location(0, 0));
        rotationLocation[1][0] = new Location(new Location(1, 0));
        rotationLocation[2][0] = new Location(new Location(1, 1));
        rotationLocation[3][0] = new Location(new Location(0, 1));

        for (int i = 0; i < rotationLocation.length; i++)
            blocks.add(new TetroBlock(blockPiece.getBlockIndex(), rotationLocation[i]));

        relativeHighlightLocations[0][0] = new Location(new Location(0, 0));
        relativeHighlightLocations[1][0] = new Location(new Location(1, 0));
        relativeHighlightLocations[0][1] = new Location(new Location(0, 1));
        relativeHighlightLocations[1][1] = new Location(new Location(1, 1));
    }

    @Override
    public boolean isRotatable() {
        return false;
    }
}