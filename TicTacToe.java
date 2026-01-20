import java.util.Scanner;

/**
 * Enhanced Command Line Tic Tac Toe Game
 * Players: Arjun (X) and Riya (O)
 * Features: Score tracking, move history, beautiful UI
 */
public class TicTacToe {

    private static final int SIZE = 3;
    private static char[][] board = new char[SIZE][SIZE];
    private static Scanner scanner = new Scanner(System.in);
    private static int arjunScore = 0;
    private static int riyaScore = 0;
    private static int drawCount = 0;
    private static int moveCount = 0;

    public static void main(String[] args) {
        displayWelcome();

        boolean playAgain;
        do {
            moveCount = 0;
            startGame();
            displayScore();
            playAgain = askReplay();
        } while (playAgain);

        displayFinalStats();
        scanner.close();
    }

    /**
     * Displays welcome banner with ASCII art
     */
    private static void displayWelcome() {
        System.out.println("\n");
        System.out.println("╔════════════════════════════════════════════╗");
        System.out.println("║     🎮 WELCOME TO TIC TAC TOE 🎮          ║");
        System.out.println("║    An Epic Battle Between Arjun & Riya    ║");
        System.out.println("╚════════════════════════════════════════════╝");
        System.out.println("\n  🔵 Player 1: Arjun (X)");
        System.out.println("  🔴 Player 2: Riya  (O)");
        System.out.println("\n  📍 Enter moves as: row column (0-2)");
        System.out.println("  ┌─────────────────────────────────┐");
        System.out.println("  │  Example: 0 1  →  Top-Middle   │");
        System.out.println("  │  Example: 2 2  →  Bottom-Right │");
        System.out.println("  └─────────────────────────────────┘\n");
    }

    /**
     * Displays final statistics
     */
    private static void displayFinalStats() {
        System.out.println("\n╔════════════════════════════════════════════╗");
        System.out.println("║           GAME SESSION SUMMARY             ║");
        System.out.println("╠════════════════════════════════════════════╣");
        System.out.println("║  🏆 Arjun's Wins    : " + String.format("%-20d", arjunScore) + "║");
        System.out.println("║  🏆 Riya's Wins     : " + String.format("%-20d", riyaScore) + "║");
        System.out.println("║  🤝 Draws           : " + String.format("%-20d", drawCount) + "║");
        System.out.println("╠════════════════════════════════════════════╣");
        System.out.println("║  👑 Overall Winner  : " + getOverallWinner() + String.format("%-20s", "") + "║");
        System.out.println("╚════════════════════════════════════════════╝\n");
        System.out.println("✨ Thanks for playing! See you next time! ✨\n");
    }

    /**
     * Starts a single game
     */
    private static void startGame() {
        initializeBoard();
        char currentPlayer = 'X';
        boolean gameOver = false;

        System.out.println("┌─── NEW GAME STARTED ───┐\n");

        while (!gameOver) {
            printBoard();
            handleMove(currentPlayer);
            moveCount++;

            if (checkWinner(currentPlayer)) {
                printBoard();
                String winner = getPlayerName(currentPlayer);
                System.out.println("\n╔═══════════════════════════════════════╗");
                System.out.println("║           🎉 VICTORY! 🎉              ║");
                System.out.println("║ " + String.format("%-35s", "  " + winner + " (" + currentPlayer + ") WINS!") + " ║");
                System.out.println("╚═══════════════════════════════════════╝\n");
                
                if (currentPlayer == 'X') {
                    arjunScore++;
                } else {
                    riyaScore++;
                }
                gameOver = true;
            } else if (isBoardFull()) {
                printBoard();
                System.out.println("\n╔═══════════════════════════════════════╗");
                System.out.println("║            🤝 DRAW! 🤝               ║");
                System.out.println("║        Both players are skilled!      ║");
                System.out.println("╚═══════════════════════════════════════╝\n");
                drawCount++;
                gameOver = true;
            } else {
                currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
            }
        }
    }

    /**
     * Initializes the board with empty cells
     */
    private static void initializeBoard() {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                board[i][j] = ' ';
            }
        }
    }

    /**
     * Prints the current game board with beautiful formatting
     */
    private static void printBoard() {
        System.out.println("\n   ┌───┬───┬───┐");
        for (int i = 0; i < SIZE; i++) {
            System.out.print(" " + i + " │ ");
            for (int j = 0; j < SIZE; j++) {
                char cell = board[i][j];
                if (cell == 'X') {
                    System.out.print("❌");
                } else if (cell == 'O') {
                    System.out.print("⭕");
                } else {
                    System.out.print("·");
                }
                System.out.print(" │ ");
            }
            System.out.println();
            if (i < SIZE - 1) {
                System.out.println("   ├───┼───┼───┤");
            }
        }
        System.out.println("   └───┴───┴───┘");
        System.out.println("     0   1   2\n");
    }

    /**
     * Handles a player's move with validation
     */
    private static void handleMove(char player) {
        int row, col;
        while (true) {
            try {
                String playerName = getPlayerName(player);
                String symbol = player == 'X' ? "❌" : "⭕";
                System.out.print("  " + symbol + " " + playerName + " (" + player + ") → Enter row column (0-2): ");
                row = scanner.nextInt();
                col = scanner.nextInt();

                if (row < 0 || row >= SIZE || col < 0 || col >= SIZE) {
                    System.out.println("  ⚠️  Invalid! Use 0-2 for both row and column.");
                } else if (board[row][col] != ' ') {
                    System.out.println("  ⚠️  Cell occupied! Pick another spot.");
                } else {
                    board[row][col] = player;
                    break;
                }
            } catch (Exception e) {
                System.out.println("  ⚠️  Invalid input! Numbers only, please.");
                scanner.nextLine(); // clear buffer
            }
        }
    }

    /**
     * Checks if the given player has won
     */
    private static boolean checkWinner(char player) {
        // Rows & Columns
        for (int i = 0; i < SIZE; i++) {
            if ((board[i][0] == player && board[i][1] == player && board[i][2] == player) ||
                (board[0][i] == player && board[1][i] == player && board[2][i] == player)) {
                return true;
            }
        }

        // Diagonals
        return (board[0][0] == player && board[1][1] == player && board[2][2] == player) ||
               (board[0][2] == player && board[1][1] == player && board[2][0] == player);
    }

    /**
     * Checks if the board is completely filled
     */
    private static boolean isBoardFull() {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                if (board[i][j] == ' ') {
                    return false;
                }
            }
        }
        return true;
    }

    /**
     * Asks players if they want to replay
     */
    private static boolean askReplay() {
        System.out.print("  ❓ Play another round? (y/n): ");
        char choice = scanner.next().toLowerCase().charAt(0);
        System.out.println();
        return choice == 'y';
    }

    /**
     * Returns player name based on symbol
     */
    private static String getPlayerName(char player) {
        return (player == 'X') ? "Arjun" : "Riya";
    }

    /**
     * Displays current score
     */
    private static void displayScore() {
        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║          CURRENT SCOREBOARD            ║");
        System.out.println("╠════════════════════════════════════════╣");
        System.out.println("║  🔵 Arjun (X): " + String.format("%-23d", arjunScore) + "║");
        System.out.println("║  🔴 Riya (O) : " + String.format("%-23d", riyaScore) + "║");
        System.out.println("║  🤝 Draws    : " + String.format("%-23d", drawCount) + "║");
        System.out.println("╚════════════════════════════════════════╝\n");
    }

    /**
     * Determines overall winner
     */
    private static String getOverallWinner() {
        if (arjunScore > riyaScore) {
            return "🔵 ARJUN";
        } else if (riyaScore > arjunScore) {
            return "🔴 RIYA";
        } else {
            return "👥 TIED";
        }
    }
