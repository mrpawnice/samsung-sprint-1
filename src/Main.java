import java.util.*;

public class Main {
    static String bigMonsterSymbol = "MS";
    static String smallMonsterSymbol = "ms";
    static String playerSymbol = "p";
    static String castleSymbol = "C";
    static String airSymbol = "";
    static int cellWidth = 4;
    static int gridSize = 5;

    static int castleX = 0;
    static int castleY = 0;
    static int playerDifficulty = 0;
    static Player player;
    static Coordinate[] monsterCoordinates = {};

    public static void main(String[] args) throws InterruptedException {
        // game startup
        if (!wantsToStartGame()) {
            System.out.print("а почему нет?");
            System.exit(0);
        }

        // game setup
        int difficulty = askDifficulty();
        RenderEngine engine = new RenderEngine();
        GameBoard board = new GameBoard(gridSize, gridSize * gridSize - gridSize - 1, difficulty);
        Player player = board.getPlayer();

        // game loop
        engine.drawSeparator();
        while(true) {
            if (board.hasLost()) {
                System.out.println("Ты был убит :D");
                break;
            }

            if (board.hasWon()) {
                System.out.println("Ну ты прямо джедай! Поздравляю с победой!");
                break;
            }

            engine.drawBoard(board);
            engine.drawPlayerStats(player);

            // ask coordinate
            Scanner scanner = new Scanner(System.in);

            System.out.print("Введи новую координату X: ");
            int nextX = scanner.nextInt() - 1;

            System.out.print("Введи новую координату Y: ");
            int nextY = scanner.nextInt() - 1;

            Coordinate newCoordinate = new Coordinate(nextX, nextY);
            if (board.canMovePlayerTo(newCoordinate)) {
                System.out.println("Координаты корректны");
                // if successfully moved into a monster, try to beat him.
                Optional<Monster> monsterWrapped = board.getMonsterAt(newCoordinate);
                monsterWrapped.ifPresentOrElse(
                        // if monster isn't null, task
                        monster -> {
                            if (monster.generateTask(board.getDifficulty())) {
                                board.movePlayerTo(newCoordinate);
                            } else {
                                player.takeDamage();
                            }
                        },
                        // otherwise there's no monster, just move the player
                        () -> {
                            board.movePlayerTo(newCoordinate);
                        }
                );
            } else {
                System.out.println("Неверные координаты");
            }

            Thread.sleep(1000);
            engine.drawSeparator();
        }
        System.out.println("Спасибо за игру.");
    }

    static boolean wantsToStartGame() {
        System.out.print("Уверен что хочешь поиграть? [ДА/НЕТ]: ");
        Scanner scanner = new Scanner(System.in);
        String answer = scanner.nextLine();

        // little easter egg
        boolean hasLf = answer.equalsIgnoreCase("LF");
        if (hasLf) {
            System.out.println("У тебя английская раскладка :D");
        }
        return answer.equalsIgnoreCase("ДА") || hasLf;
    }

    static int askDifficulty() {
        System.out.print("Выбери сложность (1 до 5): ");
        Scanner scanner = new Scanner(System.in);
        int difficulty = scanner.nextInt();
        if (difficulty > 5 || difficulty < 1) {
            System.out.println("Некоррекнтая сложность");
            System.exit(1);
        }
        return difficulty;
    }
}