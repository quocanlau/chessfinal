package model.pieces;

import model.Board;

public class Knight extends Piece {

    public Knight(boolean isWhite) {
        super(isWhite);
    }

    @Override
    public boolean isValidMove(Board board, int fr, int fc, int tr, int tc) {

        int dr = Math.abs(fr - tr);
        int dc = Math.abs(fc - tc);

        boolean isLShape = (dr == 2 && dc == 1) || (dr == 1 && dc == 2);

        if (!isLShape) return false;

        if (board.getPiece(tr, tc) == null) return true;

        return board.getPiece(tr, tc).isWhite() != this.isWhite;
    }

    @Override
    public char getSymbol() {
        return isWhite ? 'N' : 'n';
    }
}