package model.pieces;

import model.Board;

public class Queen extends Piece {

    public Queen(boolean isWhite) {
        super(isWhite);
    }

    @Override
    public boolean isValidMove(Board board, int fr, int fc, int tr, int tc) {

        boolean rookMove = (fr == tr || fc == tc);
        boolean bishopMove = Math.abs(fr - tr) == Math.abs(fc - tc);

        if (!rookMove && !bishopMove) return false;

        int rowStep = Integer.compare(tr, fr);
        int colStep = Integer.compare(tc, fc);

        int r = fr + rowStep;
        int c = fc + colStep;

        while (r != tr || c != tc) {
            if (board.getPiece(r, c) != null) return false;
            r += rowStep;
            c += colStep;
        }

        if (board.getPiece(tr, tc) == null) return true;
        return board.getPiece(tr, tc).isWhite() != this.isWhite;
    }

    @Override
    public char getSymbol() {
        return isWhite ? 'Q' : 'q';
    }
}