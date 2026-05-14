package model;

import java.util.Scanner;
import model.pieces.Piece;

public class Game {

    private Board board;
    private boolean whiteTurn = true;

    public Game() {
        board = new Board();
    }
    
    public Game(Board board) {
        this.board = board;
    }

    public void start() {

        Scanner sc = new Scanner(System.in);

        while (true) {
            board.printBoard();
            System.out.println((whiteTurn ? "White" : "Black") + " turn");

            System.out.print("Enter move (e.g. a2 a4): ");
            String from = sc.next();
            String to = sc.next();

            int[] fromPos = parsePosition(from);
            int[] toPos = parsePosition(to);

            int fr = fromPos[0];
            int fc = fromPos[1];
            int tr = toPos[0];
            int tc = toPos[1];

            if (!isInsideBoard(fr, fc) || !isInsideBoard(tr, tc)) {
                System.out.println("Out of board!");
                continue;
            }

            Piece piece = board.getPiece(fr, fc);

            if (piece == null || piece.isWhite() != whiteTurn) {
                System.out.println("Invalid piece!");
                continue;
            }

            if (!piece.isValidMove(board, fr, fc, tr, tc)) {
                System.out.println("Invalid move!");
                continue;
            }

            board.movePiece(new Move(fr, fc, tr, tc));
            whiteTurn = !whiteTurn;
        }
    }

    private int[] parsePosition(String pos) {
        int col = pos.charAt(0) - 'a';
        int row = 8 - Character.getNumericValue(pos.charAt(1));
        return new int[]{row, col};
    }

    private boolean isInsideBoard(int r, int c) {
        return r >= 0 && r < 8 && c >= 0 && c < 8;
    }
}
