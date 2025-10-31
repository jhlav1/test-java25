import java.util.Arrays;

public class SimpleBoardGame {
    private static final int SIZE = 6;
    private char[][] board = new char[SIZE][SIZE];
    private InputHandler inputHandler = new InputHandler();

    public SimpleBoardGame() {
        for (char[] row : board) {
            Arrays.fill(row, '.');
        }
    }

    private void printBoard() {
        System.out.print("  ");
        for (int c = 1; c <= SIZE; c++) {
            System.out.print(c + " ");
        }
        System.out.println();

        for (int r = 0; r < SIZE; r++) {
            System.out.print((char) ('a' + r) + " ");
            for (int c = 0; c < SIZE; c++) {
                System.out.print(board[r][c] + " ");
            }
            System.out.println();
        }
        System.out.println();
    }

    private void run() {
        System.out.println("Välkommen! Ange position (t.ex. b3) eller 'quit' för att avsluta.\n");
        printBoard();

        java.util.Scanner scanner = new java.util.Scanner(System.in);

        while (true) {
            System.out.print("> ");
            String raw = scanner.nextLine().trim();

            if (raw.equalsIgnoreCase("quit")) {
                System.out.println("Tack för spelet!");
                break;
            }

            // Återanvänd InputHandler för att tolka drag
            // Vi simulerar att vi matar in samma sträng igen
            // (Lite fusk, men funkar för test!)
            java.util.Scanner tempScanner = new java.util.Scanner(raw);
            // Byt ut scanner tillfälligt
            try {
                java.lang.reflect.Field field = InputHandler.class.getDeclaredField("scanner");
                field.setAccessible(true);
                field.set(inputHandler, tempScanner);
            } catch (Exception e) {
                // Ignorera – vi kör manuellt istället
            }

            int[] move = inputHandler.getMove();
            if (move == null) {
                System.out.println("Försök igen.");
                continue;
            }

            int row = move[0];
            int col = move[1];

            if (board[row][col] != '.') {
                System.out.println("Den rutan är redan upptagen!");
                continue;
            }

            board[row][col] = 'X';
            System.out.println("Du placerade X på " + (char) ('a' + row) + (col + 1));
            printBoard();
        }
        scanner.close();
    }

    // test comment
    public static void main(String[] args) {
        SimpleBoardGame game = new SimpleBoardGame();
        game.run();
        game.inputHandler.close();
    }
}
