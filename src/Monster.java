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
        int x = InputHelper.RANDOM.nextInt(300);
        int y = InputHelper.RANDOM.nextInt(300);
        int trueAnswer = x + y;

        System.out.println("Сейчас получишь у меня, Герой! — монстр готовился к атаке");
        System.out.print("Реши пример: `" + x + " + " + y + "`: ");
        int answer = InputHelper.SCANNER.nextInt();

        if (answer == trueAnswer) {
            System.out.println("Верно! Монстр побежден!\nААААААААААА! — монстр исчезает");
            return true;
        } else {
            System.out.println("Неверно! Монстр отнимает у тебя одну единицу жизни");
            return false;
        }
    }
}
