package tetris;

abstract class NonRotatablePiece extends AbstractPiece {

    NonRotatablePiece(TetrisBoard board, BlockPieces blockPiece) {
        super(board, blockPiece);
    }

    @Override
    void rotate() { }
}
