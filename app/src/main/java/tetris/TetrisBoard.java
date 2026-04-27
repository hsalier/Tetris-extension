package tetris;

import ch.aplu.jgamegrid.Location;

public interface TetrisBoard {
    boolean isInsideBoundary(Location location);  // used in canRotate(), advance()
    void onBlockLanded();                          // replaces createRandomTetrisBlock() + moveToNextTetris()
    void gameOver();                             // replaces gameOver()
    void speedup();                                // used in drop()
    void highlightLocations(Location l, boolean highlight); // used in highlightLocation()
}
