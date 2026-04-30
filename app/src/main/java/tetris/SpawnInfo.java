package tetris;

import ch.aplu.jgamegrid.Location;

class SpawnInfo {
    private final AbstractPiece piece;
    private final Location spawnLoc;
    private final int speed;

    public SpawnInfo(AbstractPiece piece, Location spawnLoc, int speed){
        this.piece = piece;
        this.spawnLoc = spawnLoc;
        this.speed = speed;
    }

    public AbstractPiece getPiece() { return piece; }
    public Location getSpawnLoc() { return spawnLoc; }
    public int getSpeed() { return speed; }

}
