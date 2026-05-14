package model.pieces;

import model.Board;

public class Pawn extends Piece {

    public Pawn(boolean isWhite) {
        super(isWhite);
    }

    @Override
    public boolean isValidMove(Board board, int fr, int fc, int tr, int tc) {

        int direction = isWhite ? -1 : 1;

        // ===== Đi 1 ô =====
        if (fc == tc && tr == fr + direction) {
            if (board.getPiece(tr, tc) == null) {
                return true;
            }
        }

        // ===== Đi 2 ô nếu chưa di chuyển =====
        if (!hasMoved && fc == tc && tr == fr + 2 * direction) {

            if (board.getPiece(fr + direction, fc) == null &&
                board.getPiece(tr, tc) == null) {

                return true;
            }
        }

        // ===== Ăn chéo =====
        if (Math.abs(tc - fc) == 1 && tr == fr + direction) {

            Piece target = board.getPiece(tr, tc);

            if (target != null && target.isWhite() != this.isWhite) {
                return true;
            }
        }

        return false;
    }

    @Override
    public char getSymbol() {
        return isWhite ? 'P' : 'p';
    }
}