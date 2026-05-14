package model.pieces;

import model.Board;

public class King extends Piece {

    public King(boolean isWhite) {
        super(isWhite);
    }

    @Override
    public boolean isValidMove(Board board, int fr, int fc, int tr, int tc) {

        int rowDiff = Math.abs(fr - tr);
        int colDiff = Math.abs(fc - tc);

        // ===== Di chuyển bình thường =====
        if (rowDiff <= 1 && colDiff <= 1) {

            if (board.getPiece(tr, tc) == null) return true;

            return board.getPiece(tr, tc).isWhite() != this.isWhite;
        }

        // ===== NHẬP THÀNH =====
        if (!hasMoved && rowDiff == 0 && colDiff == 2) {

            // King side
            if (tc > fc) {
                Piece rook = board.getPiece(fr, 7);

                if (rook instanceof Rook && !rook.hasMoved()) {
                    if (board.getPiece(fr, 5) == null &&
                        board.getPiece(fr, 6) == null) {
                        return true;
                    }
                }
            }

            // Queen side
            if (tc < fc) {
                Piece rook = board.getPiece(fr, 0);

                if (rook instanceof Rook && !rook.hasMoved()) {
                    if (board.getPiece(fr, 1) == null &&
                        board.getPiece(fr, 2) == null &&
                        board.getPiece(fr, 3) == null) {
                        return true;
                    }
                }
            }
        }

        return false;
    }

    @Override
    public char getSymbol() {
        return isWhite ? 'K' : 'k';
    }
}