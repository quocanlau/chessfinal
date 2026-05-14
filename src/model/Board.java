package model;

import model.pieces.*;

public class Board {

    private Piece[][] board;

    public Board() {

        board = new Piece[8][8];

        setup();
    }

    public Board(String serialized) {

        board = new Piece[8][8];

        if (
                serialized != null
                && !serialized.trim().isEmpty()
        ) {

            if (serialized.contains("/")) {

                loadFromFEN(serialized);

            } else if (serialized.length() == 64) {

                loadFromString(serialized);

            } else {

                setup();
            }

        } else {

            setup();
        }
    }

    private void loadFromString(String serialized) {

        for (int r = 0; r < 8; r++) {

            for (int c = 0; c < 8; c++) {

                char symbol =
                        serialized.charAt(r * 8 + c);

                board[r][c] = createPiece(symbol);
            }
        }
    }

    private void loadFromFEN(String fen) {

        String[] parts = fen.split(" ");

        String[] ranks = parts[0].split("/");

        for (int r = 0; r < 8; r++) {

            int c = 0;

            for (char ch : ranks[r].toCharArray()) {

                if (Character.isDigit(ch)) {

                    c += Character.getNumericValue(ch);

                } else {

                    board[r][c] = createPiece(ch);

                    c++;
                }
            }
        }
    }

    public String serialize() {

        return toFEN(true);
    }

    public String toFEN(boolean whiteTurn) {

        StringBuilder fen = new StringBuilder();

        for (int r = 0; r < 8; r++) {

            int emptyCount = 0;

            for (int c = 0; c < 8; c++) {

                Piece piece = board[r][c];

                if (piece == null) {

                    emptyCount++;

                } else {

                    if (emptyCount > 0) {

                        fen.append(emptyCount);

                        emptyCount = 0;
                    }

                    fen.append(piece.getSymbol());
                }
            }

            if (emptyCount > 0) {

                fen.append(emptyCount);
            }

            if (r < 7) {

                fen.append('/');
            }
        }

        fen.append(' ');

        fen.append(whiteTurn ? 'w' : 'b');

        fen.append(" - - 0 1");

        return fen.toString();
    }

    public static boolean parseActiveColorFromFEN(
            String fen
    ) {

        if (
                fen == null
                || !fen.contains(" ")
        ) {

            return true;
        }

        String[] parts = fen.split(" ");

        return parts.length > 1
                && "b".equals(parts[1])
                ? false
                : true;
    }

    private Piece createPiece(char symbol) {

        switch (symbol) {

            case 'P':
                return new Pawn(true);

            case 'p':
                return new Pawn(false);

            case 'R':
                return new Rook(true);

            case 'r':
                return new Rook(false);

            case 'N':
                return new Knight(true);

            case 'n':
                return new Knight(false);

            case 'B':
                return new Bishop(true);

            case 'b':
                return new Bishop(false);

            case 'Q':
                return new Queen(true);

            case 'q':
                return new Queen(false);

            case 'K':
                return new King(true);

            case 'k':
                return new King(false);

            default:
                return null;
        }
    }

    private void setup() {

        /**
         * Pawn
         */
        for (int i = 0; i < 8; i++) {

            board[6][i] = new Pawn(true);

            board[1][i] = new Pawn(false);
        }

        /**
         * Rook
         */
        board[7][0] = new Rook(true);
        board[7][7] = new Rook(true);

        board[0][0] = new Rook(false);
        board[0][7] = new Rook(false);

        /**
         * Knight
         */
        board[7][1] = new Knight(true);
        board[7][6] = new Knight(true);

        board[0][1] = new Knight(false);
        board[0][6] = new Knight(false);

        /**
         * Bishop
         */
        board[7][2] = new Bishop(true);
        board[7][5] = new Bishop(true);

        board[0][2] = new Bishop(false);
        board[0][5] = new Bishop(false);

        /**
         * Queen
         */
        board[7][3] = new Queen(true);

        board[0][3] = new Queen(false);

        /**
         * King
         */
        board[7][4] = new King(true);

        board[0][4] = new King(false);
    }

    public Piece getPiece(int row, int col) {

        return board[row][col];
    }

    public void setPiece(
            int row,
            int col,
            Piece piece
    ) {

        board[row][col] = piece;
    }

    /**
     * Move quân cờ
     */
    public void movePiece(Move move) {

        int fr = move.getFromRow();
        int fc = move.getFromCol();

        int tr = move.getToRow();
        int tc = move.getToCol();

        Piece piece = board[fr][fc];

        /**
         * Nhập thành
         */
        if (
                piece instanceof King
                && Math.abs(tc - fc) == 2
        ) {

            // king side
            if (tc == 6) {

                board[tr][5] = board[tr][7];

                board[tr][7] = null;

                board[tr][5].setMoved();
            }

            // queen side
            if (tc == 2) {

                board[tr][3] = board[tr][0];

                board[tr][0] = null;

                board[tr][3].setMoved();
            }
        }

        board[tr][tc] = piece;

        board[fr][fc] = null;

        if (
                !(piece instanceof Pawn
                        && (tr == 0 || tr == 7))
        ) {

            piece.setMoved();
        }
    }

    /**
     * Debug console board
     */
    public void printBoard() {

        for (int r = 0; r < 8; r++) {

            System.out.print((8 - r) + " ");

            for (int c = 0; c < 8; c++) {

                if (board[r][c] == null) {

                    System.out.print(". ");

                } else {

                    System.out.print(
                            board[r][c].getSymbol() + " "
                    );
                }
            }

            System.out.println();
        }

        System.out.println("  a b c d e f g h\n");
    }

    /**
     * Kiểm tra vua có đang bị chiếu không
     */
    public boolean isKingInCheck(
            boolean isWhiteTeam
    ) {

        int kingRow = -1;
        int kingCol = -1;

        /**
         * Tìm vua
         */
        outerLoop:
        for (int r = 0; r < 8; r++) {

            for (int c = 0; c < 8; c++) {

                Piece p = getPiece(r, c);

                if (
                        p != null
                        && p.isWhite() == isWhiteTeam
                        && p instanceof King
                ) {

                    kingRow = r;
                    kingCol = c;

                    break outerLoop;
                }
            }
        }

        /**
         * Không tìm thấy vua
         */
        if (kingRow == -1) {

            return false;
        }

        /**
         * Kiểm tra quân địch
         * có thể ăn vua không
         */
        for (int r = 0; r < 8; r++) {

            for (int c = 0; c < 8; c++) {

                Piece enemy = getPiece(r, c);

                if (
                        enemy != null
                        && enemy.isWhite() != isWhiteTeam
                ) {

                    if (
                            enemy.isValidMove(
                                    this,
                                    r,
                                    c,
                                    kingRow,
                                    kingCol
                            )
                    ) {

                        return true;
                    }
                }
            }
        }

        return false;
    }

    /**
     * Kiểm tra nước đi có an toàn không
     */
    public boolean isSafeMove(
            Move move,
            boolean isWhiteTeam
    ) {

        int fromR = move.getFromRow();
        int fromC = move.getFromCol();

        int toR = move.getToRow();
        int toC = move.getToCol();

        Piece movingPiece =
                getPiece(fromR, fromC);

        Piece capturedPiece =
                getPiece(toR, toC);

        /**
         * Backup rook khi nhập thành
         */
        Piece rookBackup = null;

        /**
         * THỬ NƯỚC ĐI
         */

        // nhập thành
        if (
                movingPiece instanceof King
                && Math.abs(toC - fromC) == 2
        ) {

            // king side
            if (toC == 6) {

                rookBackup = board[toR][7];

                board[toR][5] = rookBackup;

                board[toR][7] = null;
            }

            // queen side
            else if (toC == 2) {

                rookBackup = board[toR][0];

                board[toR][3] = rookBackup;

                board[toR][0] = null;
            }
        }

        // move quân
        board[toR][toC] = movingPiece;

        board[fromR][fromC] = null;

        /**
         * Kiểm tra vua có bị chiếu không
         */
        boolean safe =
                !isKingInCheck(isWhiteTeam);

        /**
         * ROLLBACK
         */
        board[fromR][fromC] = movingPiece;

        board[toR][toC] = capturedPiece;

        // rollback nhập thành
        if (
                movingPiece instanceof King
                && Math.abs(toC - fromC) == 2
        ) {

            // king side
            if (toC == 6) {

                board[toR][7] = rookBackup;

                board[toR][5] = null;
            }

            // queen side
            else if (toC == 2) {

                board[toR][0] = rookBackup;

                board[toR][3] = null;
            }
        }

        return safe;
    }
}