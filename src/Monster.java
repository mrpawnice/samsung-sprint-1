import java.util.Random;
import java.util.Scanner;

public class Monster extends GridCell {

    Monster(Coordinate coordinate) {
        super(coordinate);
    }

    @Override
    String getSymbol() {
        return "Мм";
    }

    boolean generateTask(int difficulty) {
        Random random = new Random();
        int x = random.nextInt(300);
        int y = random.nextInt(300);
        int trueAnswer = x + y;

        System.out.println("Сейчас получишь у меня, Герой! — монстр готовился к атаке");
        System.out.print("Реши пример: `" + x + " + " + y + "`: ");
        Scanner scanner = new Scanner(System.in);
        int answer = scanner.nextInt();

        if (answer == trueAnswer) {
            System.out.println("Верно! Монстр побежден!\nААААААААААА! — монстр выкрикнул последние слова");
            return true;
        } else {
            System.out.println("Неверно! Монстр отнимает у тебя одну единицу жизни");
            return false;
        }
    }
}
