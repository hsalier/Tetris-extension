package tetris;
import ch.aplu.jgamegrid.Location;

abstract class RotatablePiece extends AbstractPiece {

    RotatablePiece(TetrisBoard board, BlockPieces blockPiece) {
        super(board, blockPiece);
    }

    @Override
    void rotate() {
        if (isStarting) return;

        int oldRotationId = rotationId;
        rotationId = (rotationId + 1) % rotationLocation[0].length;

        if (canRotate(rotationId)) {
            for (TetroBlock a : blocks) {
                Location loc = new Location(
                        getX() + a.getRelativeLocation(rotationId).x,
                        getY() + a.getRelativeLocation(rotationId).y
                );
                a.setLocation(loc);
            }
        } else {
            rotationId = oldRotationId;
        }
    }
}
