// I.java
package tetris;

import ch.aplu.jgamegrid.*;

import java.util.ArrayList;

class I extends AbstractPiece {
    private final BlockPieces blockPiece = BlockPieces.I;
    // private Location[][] rotationLocation = new Location[4][4];
    // private Location[][] relativeHighlightLocations = new Location[4][1];
    // private Location[][] absoluteHighlightLocations = new Location[4][1];

    //set class u also set the rotation
    I(Tetris tetris, BlockPieces blockPiece) {
        super(tetris, blockPiece);
        // rotationId 0
        rotationLocation[0][0] = new Location(new Location(0, 0));
        rotationLocation[1][0] = new Location(new Location(1, 0));
        rotationLocation[2][0] = new Location(new Location(2, 0));
        rotationLocation[3][0] = new Location(new Location(3, 0));
        // rotationId 1
        rotationLocation[0][1] = new Location(new Location(0, 0));
        rotationLocation[1][1] = new Location(new Location(0, 1));
        rotationLocation[2][1] = new Location(new Location(0, 2));
        rotationLocation[3][1] = new Location(new Location(0, 3));
        // rotationId 2
        rotationLocation[0][2] = new Location(new Location(0, 0));
        rotationLocation[1][2] = new Location(new Location(1, 0));
        rotationLocation[2][2] = new Location(new Location(2, 0));
        rotationLocation[3][2] = new Location(new Location(3, 0));
        // rotationId 3
        rotationLocation[0][3] = new Location(new Location(0, 0));
        rotationLocation[1][3] = new Location(new Location(0, 1));
        rotationLocation[2][3] = new Location(new Location(0, 2));
        rotationLocation[3][3] = new Location(new Location(0, 3));

        for (int i = 0; i < rotationLocation.length; i++)
            blocks.add(new TetroBlock(blockPiece.getBlockIndex(), rotationLocation[i]));

        relativeHighlightLocations[0][0] = new Location(new Location(0, 0));
        relativeHighlightLocations[1][0] = new Location(new Location(1, 0));
        relativeHighlightLocations[2][0] = new Location(new Location(2, 0));
        relativeHighlightLocations[3][0] = new Location(new Location(3, 0));
    }

