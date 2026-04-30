package tetris;

import ch.aplu.jgamegrid.Location;

public class SpawnInfo {
    public final AbstractPiece piece;
    public final Location spawnLoc;
    public final int speed;

    public SpawnInfo(AbstractPiece piece, Location spawnLoc, int speed){
        this.piece = piece;
        this.spawnLoc = spawnLoc;
        this.speed = speed;
    }
}
