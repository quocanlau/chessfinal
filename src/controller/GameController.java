package controller;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javax.swing.JOptionPane;

import model.Board;
import model.Game;
import model.Move;
import model.User;
import model.UserDAO;
import model.pieces.Piece;

import view.CenterPanel;
import view.ChessPiece;
import view.PieceColor;
import view.PieceType;

public class GameController {

    private Board board;
    private Game game;
    private CenterPanel centerPanel;
    private User currentUser;
    private UserDAO userDAO;

    private boolean whiteTurn = true;

    private int selectedRow = -1;
    private int selectedCol = -1;

    private List<String> moveHistory = new ArrayList<>();

    public GameController(CenterPanel centerPanel, User currentUser) {

        this.centerPanel = centerPanel;
        this.currentUser = currentUser;
        this.userDAO = new UserDAO();

        if (currentUser != null
                && currentUser.getLastBoardState() != null
                && !currentUser.getLastBoardState().trim().isEmpty()) {

            this.board = new Board(currentUser.getLastBoardState());

            this.whiteTurn =
                    Board.parseActiveColorFromFEN(
                            currentUser.getLastBoardState());

            if (currentUser.getLastMoveList() != null
                    && !currentUser.getLastMoveList().trim().isEmpty()) {

                this.moveHistory = new ArrayList<>(
                        Arrays.asList(
                                currentUser.getLastMoveList().split(",")
                        )
                );
            }

        } else {
            this.board = new Board();
        }

        this.game = new Game(board);

        syncBoardToGUI();
    }

    /**
     * Đồng bộ board sang GUI
     */
    private void syncBoardToGUI() {

        for (int i = 0; i < 8; i++) {

            for (int j = 0; j < 8; j++) {

                centerPanel.boardCells[i][j].RemoveImage();

                Piece piece = board.getPiece(i, j);

                if (piece != null) {

                    ChessPiece chessPiece = new ChessPiece(
                            convertPieceTypeToEnum(piece),
                            piece.isWhite()
                                    ? PieceColor.WHITE
                                    : PieceColor.BLACK
                    );

                    centerPanel.boardCells[i][j]
                            .AddImage(chessPiece);
                }
            }
        }
    }

    public void onCellClicked(int row, int col) {

        if (selectedRow == -1) {

            Piece piece = board.getPiece(row, col);

            if (piece != null
                    && piece.isWhite() == whiteTurn) {

                selectedRow = row;
                selectedCol = col;

                centerPanel.boardCells[row][col].Select();

                showValidMoves(piece, row, col);

            } else {

                centerPanel.DeselectAllCells();

                selectedRow = -1;
                selectedCol = -1;

                System.out.println("Không hợp lệ!");
            }

        } else if (selectedRow == row
                && selectedCol == col) {

            centerPanel.DeselectAllCells();

            selectedRow = -1;
            selectedCol = -1;

        } else {

            tryMove(selectedRow, selectedCol, row, col);

            centerPanel.DeselectAllCells();

            selectedRow = -1;
            selectedCol = -1;
        }
    }

    /**
     * Highlight các nước đi hợp lệ
     * Có kiểm tra vua bị chiếu
     */
    private void showValidMoves(
            Piece selectedPiece,
            int fromRow,
            int fromCol
    ) {

        for (int r = 0; r < 8; r++) {

            for (int c = 0; c < 8; c++) {

                if (selectedPiece.isValidMove(
                        board,
                        fromRow,
                        fromCol,
                        r,
                        c
                )) {

                    Move testMove =
                            new Move(fromRow, fromCol, r, c);

                    // BLOCK nếu sau nước đi vua vẫn bị chiếu
                    if (!board.isSafeMove(
                            testMove,
                            selectedPiece.isWhite()
                    )) {
                        continue;
                    }

                    Piece targetPiece =
                            board.getPiece(r, c);

                    if (targetPiece == null) {

                        centerPanel.boardCells[r][c]
                                .Highlight(
                                        new Color(125, 255, 147)
                                );

                    } else if (
                            targetPiece.isWhite()
                                    != selectedPiece.isWhite()
                    ) {

                        centerPanel.boardCells[r][c]
                                .Highlight(
                                        new Color(255, 125, 125)
                                );
                    }
                }
            }
        }
    }

    /**
     * Xử lý di chuyển quân cờ
     */
    private void tryMove(
            int fromRow,
            int fromCol,
            int toRow,
            int toCol
    ) {

        Piece piece =
                board.getPiece(fromRow, fromCol);

        Piece targetPiece =
                board.getPiece(toRow, toCol);

        if (!piece.isValidMove(
                board,
                fromRow,
                fromCol,
                toRow,
                toCol
        )) {

            System.out.println("Nước đi không hợp lệ!");

            return;
        }

        Move testMove =
                new Move(fromRow, fromCol, toRow, toCol);

        // BLOCK nước đi nếu vua vẫn bị chiếu
        if (!board.isSafeMove(
                testMove,
                piece.isWhite()
        )) {

            System.out.println(
                    "Không thể đi vì vua đang bị chiếu!"
            );

            return;
        }

        boolean isKingCaptured = false;

        if (targetPiece != null
                && targetPiece.getClass()
                .getSimpleName()
                .equalsIgnoreCase("King")) {

            isKingCaptured = true;
        }

        board.movePiece(testMove);

        String moveText =
                convertToAlgebraic(
                        fromRow,
                        fromCol,
                        toRow,
                        toCol
                );

        moveHistory.add(moveText);

        syncBoardToGUI();

        /**
         * Phong hậu
         */
        if (piece instanceof model.pieces.Pawn) {

            if (
                    (piece.isWhite() && toRow == 0)
                            || (!piece.isWhite() && toRow == 7)
            ) {

                PieceType promotionChoice =
                        showPromotionDialog(piece.isWhite());

                if (promotionChoice != null) {

                    promotePawn(
                            toRow,
                            toCol,
                            promotionChoice,
                            piece.isWhite()
                    );

                    syncBoardToGUI();
                }
            }
        }

        /**
         * Ăn vua => kết thúc game
         */
        if (isKingCaptured) {

            String winner =
                    whiteTurn ? "TRẮNG" : "ĐEN";

            JOptionPane.showMessageDialog(
                    null,
                    "Bên "
                            + winner
                            + " đã ăn được Tướng!\n"
                            + "Chúc mừng bên "
                            + winner
                            + " giành chiến thắng!",
                    "Kết thúc ván cờ",
                    JOptionPane.INFORMATION_MESSAGE
            );

            resetGame();

            return;
        }

        whiteTurn = !whiteTurn;

        System.out.println(
                (whiteTurn ? "White" : "Black")
                        + " turn"
        );

        /**
         * Checkmate
         */
        if (isCheckmate(whiteTurn)) {

            String winner =
                    whiteTurn ? "Đen" : "Trắng";

            JOptionPane.showMessageDialog(
                    null,
                    "Chiếu bí! " + winner + " thắng!"
            );

            centerPanel.setGameController(null);
        }
    }

    public void resetGame() {

        centerPanel.DeselectAllCells();

        selectedRow = -1;
        selectedCol = -1;

        this.board = new Board();

        this.whiteTurn = true;

        this.moveHistory.clear();

        syncBoardToGUI();

        System.out.println("RESET GAME");
    }

    public void saveProgress() {

        if (currentUser == null) {

            JOptionPane.showMessageDialog(
                    null,
                    "Không có người chơi.",
                    "Lỗi",
                    JOptionPane.ERROR_MESSAGE
            );

            return;
        }

        String boardState =
                board.toFEN(whiteTurn);

        String moveList =
                String.join(",", moveHistory);

        if (
                userDAO.saveProgress(
                        currentUser,
                        boardState,
                        moveList
                )
        ) {

            JOptionPane.showMessageDialog(
                    null,
                    "Đã lưu tiến trình.",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
            );

        } else {

            JOptionPane.showMessageDialog(
                    null,
                    "Lưu thất bại.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    public void showMoveHistory() {

        if (moveHistory.isEmpty()) {

            JOptionPane.showMessageDialog(
                    null,
                    "Chưa có lịch sử.",
                    "History",
                    JOptionPane.INFORMATION_MESSAGE
            );

            return;
        }

        StringBuilder history =
                new StringBuilder();

        for (int i = 0; i < moveHistory.size(); i++) {

            history.append(i + 1)
                    .append(". ")
                    .append(moveHistory.get(i))
                    .append("\n");
        }

        JOptionPane.showMessageDialog(
                null,
                history.toString(),
                "Lịch sử",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    /**
     * Checkmate
     */
    private boolean isCheckmate(boolean isWhiteTeam) {

        if (!board.isKingInCheck(isWhiteTeam)) {
            return false;
        }

        for (int r = 0; r < 8; r++) {

            for (int c = 0; c < 8; c++) {

                Piece p = board.getPiece(r, c);

                if (p != null
                        && p.isWhite() == isWhiteTeam) {

                    for (int nextR = 0; nextR < 8; nextR++) {

                        for (int nextC = 0; nextC < 8; nextC++) {

                            if (
                                    p.isValidMove(
                                            board,
                                            r,
                                            c,
                                            nextR,
                                            nextC
                                    )
                            ) {

                                Move testMove =
                                        new Move(
                                                r,
                                                c,
                                                nextR,
                                                nextC
                                        );

                                if (
                                        board.isSafeMove(
                                                testMove,
                                                isWhiteTeam
                                        )
                                ) {

                                    return false;
                                }
                            }
                        }
                    }
                }
            }
        }

        return true;
    }

    private String convertToAlgebraic(
            int fromRow,
            int fromCol,
            int toRow,
            int toCol
    ) {

        return positionToLabel(fromRow, fromCol)
                + positionToLabel(toRow, toCol);
    }

    private String positionToLabel(int row, int col) {

        char file = (char) ('a' + col);

        char rank = (char) ('8' - row);

        return "" + file + rank;
    }

    private PieceType convertPieceTypeToEnum(Piece piece) {

        String className =
                piece.getClass().getSimpleName();

        return PieceType.valueOf(
                className.toUpperCase()
        );
    }

    /**
     * Dialog phong hậu
     */
    private PieceType showPromotionDialog(
            boolean isWhite
    ) {

        String[] options = {
                "Queen",
                "Rook",
                "Bishop",
                "Knight"
        };

        String color =
                isWhite ? "White" : "Black";

        int choice =
                JOptionPane.showOptionDialog(
                        null,
                        color
                                + " pawn reaches the end!",
                        "Pawn Promotion",
                        JOptionPane.DEFAULT_OPTION,
                        JOptionPane.QUESTION_MESSAGE,
                        null,
                        options,
                        options[0]
                );

        if (choice == -1) {
            return PieceType.QUEEN;
        }

        switch (choice) {

            case 0:
                return PieceType.QUEEN;

            case 1:
                return PieceType.ROOK;

            case 2:
                return PieceType.BISHOP;

            case 3:
                return PieceType.KNIGHT;

            default:
                return PieceType.QUEEN;
        }
    }

    /**
     * Phong tốt
     */
    private void promotePawn(
            int row,
            int col,
            PieceType newType,
            boolean isWhite
    ) {

        Piece newPiece = null;

        switch (newType) {

            case QUEEN:
                newPiece =
                        new model.pieces.Queen(isWhite);
                break;

            case ROOK:
                newPiece =
                        new model.pieces.Rook(isWhite);
                break;

            case BISHOP:
                newPiece =
                        new model.pieces.Bishop(isWhite);
                break;

            case KNIGHT:
                newPiece =
                        new model.pieces.Knight(isWhite);
                break;
        }

        if (newPiece != null) {

            board.setPiece(row, col, newPiece);

            System.out.println(
                    "Pawn promoted to "
                            + newType
            );
        }
    }
}