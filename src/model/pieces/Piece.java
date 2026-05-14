package model.pieces;

import model.Board;

public abstract class Piece {

    protected boolean isWhite;

    public Piece(boolean isWhite) {
        this.isWhite = isWhite;
    }

    public boolean isWhite() {
        return isWhite;
    }

    public abstract boolean isValidMove(Board board, int fromRow, int fromCol, int toRow, int toCol);

    public abstract char getSymbol();
    protected boolean hasMoved = false;

public void setMoved() {
    hasMoved = true;
}

public boolean hasMoved() {
    return hasMoved;
}
}
