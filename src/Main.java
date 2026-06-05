import java.util.*;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        // game startup
        if (!wantsToStartGame()) {
            System.out.print("а почему нет?");
            System.exit(0);
        }

        // game setup
        int gridSize = 5;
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

            System.out.print("Введи новую координату X: ");
            int nextX = InputHelper.SCANNER.nextInt() - 1;

            System.out.print("Введи новую координату Y: ");
            int nextY = InputHelper.SCANNER.nextInt() - 1;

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

            Thread.sleep(1000); // let user read
            engine.drawSeparator();
        }
        System.out.println("Спасибо за игру.");
    }

    static boolean wantsToStartGame() {
        System.out.print("Уверен что хочешь поиграть? [ДА/НЕТ]: ");
        String answer = InputHelper.SCANNER.nextLine();

        // little easter eggs because
        if (answer.equalsIgnoreCase("LF")) {
            System.out.println("У тебя английская раскладка :D");
            return true;
        }

        if (answer.equalsIgnoreCase("НУЫ")) {
            System.out.println("Да, сэр!");
            return true;
        }

        if (answer.equalsIgnoreCase("YES")) {
            System.out.println("Yes, sir!");
            return true;
        }

        if (answer.equalsIgnoreCase("ЙЕС")) {
            System.out.println("Я гениальный сыщик!");
            return true;
        }

        if (answer.equalsIgnoreCase("dQw4w9WgXcQ") || answer.equalsIgnoreCase("rick") || answer.equalsIgnoreCase("rickroll")) {
            System.out.println("\nNever gonna give you up...");
            System.out.println("Never gonna let you down...");
            System.out.println("Never gonna run around and desert you!\n");
            return true;
        }
        if (answer.isEmpty()) {
            System.out.println("Ну ладно, молчание — знак согласия.");
            return true;
        }
        if (answer.equals("42")) {
            System.out.println("Ответ на главный вопрос жизни и вселенной?");
            return true;
        }
        if (answer.equalsIgnoreCase("sudo yes")) {
            System.out.println("тут root права тебе не помогут))");
            return true;
        }

        if (answer.equalsIgnoreCase("1")) {
            System.out.println("О, вы из компьютера?");
            return true;
        }
        return answer.equalsIgnoreCase("ДА");
    }

    static int askDifficulty() throws InterruptedException {
        System.out.print("Выбери сложность (1 до 5): ");
        int difficulty = InputHelper.SCANNER.nextInt();
        if (difficulty > 5) {
            System.out.println("Ладно *вздыхает* Хардкор, так хардкор)");
            Thread.sleep(1000);
        }
        if (difficulty <= 0) {
            System.out.println("Идешь против системы? Ну ты главное на большого не натыкайся. Просто говорю :)");
            Thread.sleep(2000);
        }
        return difficulty;
    }
}