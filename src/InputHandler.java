import java.util.Scanner;

public class InputHandler {

    private Scanner scanner;

    public InputHandler() {
        scanner = new Scanner(System.in);
    }

    public int[] getMove() {
        System.out.print("> ");
        String input = scanner.nextLine().trim().toLowerCase();
        if (input.length() < 2) {
            System.out.println("Ogiltig inmatning. Ange t.ex. 'b2'.");
            return null;
        }

        int row = input.charAt(0) - 'a';
        int col;
        try {
            col = Integer.parseInt(input.substring(1)) - 1;
        } catch (NumberFormatException e) {
            System.out.println("Ogiltig kolumn. Ange ett nummer mellan 1 och 6.");
            return null;
        }

        if (row < 0 || row >= 6 || col < 0 || col >= 6) {
            System.out.println("Rutan är utanför spelplanen. Välj t.ex. 'a1' till 'f6'.");
            return null;
        }
        return new int[]{row, col};
    }

    public void close() {
        scanner.close();
    }
}
