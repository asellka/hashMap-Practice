import java.util.Scanner;

public class Morskoyboy {

    static String playerName1 = "Player#1";
    static String playerName2 = "Player#2";
    static Scanner scanner = new Scanner(System.in);

    static int[][] battlefield1 = new int[10][10];
    static int[][] battlefield2 = new int[10][10];
    static int[][] monitor1 = new int[10][10];
    static int[][] monitor2 = new int[10][10];

    public static void main(String[] args) {

        System.out.println("Player#1, enter your name:");
        playerName1 = scanner.nextLine();

        System.out.println("Player#2, enter your name:");
        playerName2 = scanner.nextLine();

        placeShips(playerName1, battlefield1);
        placeShips(playerName2, battlefield2);

        while (true) {
            makeTurn(playerName1, monitor1, battlefield2);
            if (isWinCondition(battlefield2)) {
                System.out.println(playerName1 + " WIN!!!");
                break;
            }

            makeTurn(playerName2, monitor2, battlefield1);
            if (isWinCondition(battlefield1)) {
                System.out.println(playerName2 + " WIN!!!");
                break;
            }
        }
    }

    // Размещение кораблей

    public static void placeShips(String playerName, int[][] battlefield) {
        int deck = 4;
        while (deck >= 1) {

            System.out.println("\n" + playerName +
                    ", place your " + deck + "-deck ship:");

            drawField(battlefield);

            System.out.println("Enter X:");
            int x = scanner.nextInt();

            System.out.println("Enter Y:");
            int y = scanner.nextInt();

            System.out.println("""
                    Choose direction:
                    1 - vertical
                    2 - horizontal""");

            int dir = scanner.nextInt();

            if (!isAvailable(x, y, deck, dir, battlefield)) {
                System.out.println("Wrong placement!");
                continue;
            }

            // ставим корабль
            for (int i = 0; i < deck; i++) {
                if (dir == 1) battlefield[x][y + i] = 1;
                else battlefield[x + i][y] = 1;
            }

            deck--;
            clearScreen();
        }
    }

    // Отрисовка поля

    public static void drawField(int[][] field) {
        System.out.println("  0 1 2 3 4 5 6 7 8 9");

        for (int y = 0; y < 10; y++) {
            System.out.print(y + " ");
            for (int x = 0; x < 10; x++) {
                System.out.print((field[x][y] == 0 ? "-" : "X") + " ");
            }
            System.out.println();
        }
    }

    // Ход игрока

    public static void makeTurn(String name, int[][] monitor, int[][] enemyField) {

        while (true) {

            System.out.println(name + ", make your turn:");

            drawMonitor(monitor);

            System.out.println("Enter X:");
            int x = scanner.nextInt();

            System.out.println("Enter Y:");
            int y = scanner.nextInt();

            if (x < 0 || x > 9 || y < 0 || y > 9) {
                System.out.println("Wrong coordinates!");
                continue;
            }

            if (monitor[x][y] != 0) {
                System.out.println("You already shot here!");
                continue;
            }

            if (enemyField[x][y] == 1) {
                System.out.println("Hit! Go again!");
                monitor[x][y] = 2;
                enemyField[x][y] = 2; // помечаем попадание
                clearScreen();
            } else {
                System.out.println("Miss!");
                monitor[x][y] = 1;
                clearScreen();
                break;
            }
        }
    }

    public static void drawMonitor(int[][] m) {
        System.out.println("  0 1 2 3 4 5 6 7 8 9");
        for (int y = 0; y < 10; y++) {
            System.out.print(y + " ");
            for (int x = 0; x < 10; x++) {
                int v = m[x][y];
                if (v == 0) System.out.print("- ");
                else if (v == 1) System.out.print(". "); // miss
                else System.out.print("X ");            // hit
            }
            System.out.println();
        }
    }

    // Проверка на победу

    public static boolean isWinCondition(int[][] battlefield) {
        for (int[] row : battlefield)
            for (int cell : row)
                if (cell == 1) return false;
        return true;
    }

    // Проверка возможности поставить корабль

    public static boolean isAvailable(int x, int y, int deck, int rotation, int[][] field) {

        // проверить что помещается
        if (rotation == 1 && y + deck > 10) return false;
        if (rotation == 2 && x + deck > 10) return false;

        // проверяем каждую палубу
        for (int i = 0; i < deck; i++) {
            int cx = x + (rotation == 2 ? i : 0);
            int cy = y + (rotation == 1 ? i : 0);

            if (field[cx][cy] != 0) return false;

            // проверяем соседей (без диагоналей)
            if (cx > 0 && field[cx - 1][cy] != 0) return false;
            if (cx < 9 && field[cx + 1][cy] != 0) return false;
            if (cy > 0 && field[cx][cy - 1] != 0) return false;
            if (cy < 9 && field[cx][cy + 1] != 0) return false;
        }

        return true;
    }

    // Очистка экрана

    public static void clearScreen() {
        try {
            if (System.getProperty("os.name").contains("Windows"))
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            else
                System.out.print("\033[H\033[2J");
        } catch (Exception ignored) {}
    }
}
