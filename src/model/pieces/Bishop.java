package model.pieces;

import model.Board;

public class Bishop extends Piece {

    public Bishop(boolean isWhite) {
        super(isWhite);
    }

    @Override
    public boolean isValidMove(Board board, int fr, int fc, int tr, int tc) {

        if (Math.abs(fr - tr) != Math.abs(fc - tc)) return false;

        if (!isPathClear(board, fr, fc, tr, tc)) return false;

        return canCapture(board, tr, tc);
    }

    private boolean isPathClear(Board board, int fr, int fc, int tr, int tc) {

        int rowStep = Integer.compare(tr, fr);
        int colStep = Integer.compare(tc, fc);

        int r = fr + rowStep;
        int c = fc + colStep;

        while (r != tr && c != tc) {
            if (board.getPiece(r, c) != null) return false;
            r += rowStep;
            c += colStep;
        }

        return true;
    }

    private boolean canCapture(Board board, int tr, int tc) {
        if (board.getPiece(tr, tc) == null) return true;
        return board.getPiece(tr, tc).isWhite() != this.isWhite;
    }

    @Override
    public char getSymbol() {
        return isWhite ? 'B' : 'b';
    }
}