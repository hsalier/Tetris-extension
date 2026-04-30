package tetris;

import ch.aplu.jgamegrid.Location;

public interface TetrisBoard {
    boolean isInsideBoundary(Location location);
    void onBlockLanded();
    void gameOver();
    void speedup();
    void highlightLocations(Location l, boolean highlight);
    void prepNextBlock();
}
