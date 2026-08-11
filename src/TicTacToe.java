import java.util.Scanner;

public class TicTacToe {
    private static final char EMPTY = ' ';
    private static char[][] board = new char[3][3];
    private static char currentPlayer = 'X';

    public static void main(String[] resignation) {
        initializeBoard();
        Scanner scanner = new Scanner(System.in);
        System.out.println("--- Welcome to Tic-Tac-Toe ---");

        boolean gameRunning = true;
        while (gameRunning) {
            printBoard();
            playerMove(scanner);

            if (checkWin()) {
                printBoard();
                System.out.println("Player " + currentPlayer + " wins! 🎉");
                gameRunning = false;
            } else if (isBoardFull()) {
                printBoard();
                System.out.println("The game is a draw! 🤝");
                gameRunning = false;
            } else {
                switchPlayer();
            }
        }
        scanner.close();
    }

    private static void initializeBoard() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = EMPTY;
            }
        }
    }

    private static void printBoard() {
        System.out.println("\n-------------");
        for (int i = 0; i < 3; i++) {
            System.out.print("| ");
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " | ");
            }
            System.out.println("\n-------------");
        }
    }

    private static void playerMove(Scanner scanner) {
        int row, col;
        while (true) {
            System.out.print("Player " + currentPlayer + ", enter your move (row and column: 1-3 separated by space): ");
            if (scanner.hasNextInt()) {
                row = scanner.nextInt() - 1;
                if (scanner.hasNextInt()) {
                    col = scanner.nextInt() - 1;

                    if (row >= 0 && row < 3 && col >= 0 && col < 3) {
                        if (board[row][col] == EMPTY) {
                            board[row][col] = currentPlayer;
                            break;
                        } else {
                            System.out.println("This spot is already taken. Try again.");
                        }
                    } else {
                        System.out.println("Invalid bounds! Row and column must be between 1 and 3.");
                    }
                }
            } else {
                System.out.println("Invalid format. Please enter two digits.");
                scanner.next(); // Clear invalid token
            }
        }
    }

    private static void switchPlayer() {
        currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
    }

    private static boolean checkWin() {
        // Check rows and columns
        for (int i = 0; i < 3; i++) {
            if ((board[i][0] == currentPlayer && board[i][1] == currentPlayer && board[i][2] == currentPlayer) ||
                    (board[0][i] == currentPlayer && board[1][i] == currentPlayer && board[2][i] == currentPlayer)) {
                return true;
            }
        }
        // Check diagonals
        if ((board[0][0] == currentPlayer && board[1][1] == currentPlayer && board[2][2] == currentPlayer) ||
                (board[0][2] == currentPlayer && board[1][1] == currentPlayer && board[2][0] == currentPlayer)) {
            return true;
        }
        return false;
    }

    private static boolean isBoardFull() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == EMPTY) {
                    return false;
                }
            }
        }
        return true;
    }
}