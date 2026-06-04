import java.util.*;

public class BigMonster extends Monster {
    BigMonster(Coordinate coordinate) {
        super(coordinate);
    }

    @Override
    boolean generateTask(int difficulty) {
        Random random = new Random();
        int x = random.nextInt(100) * difficulty;
        int y = random.nextInt(100) * difficulty;
        int trueAnswer = x * y;

        System.out.println("Спрашивать разрешения не учили? — монстр был в ярости");
        System.out.print("Реши пример: `" + x + " * " + y + "`: ");
        Scanner scanner = new Scanner(System.in);
        int answer = scanner.nextInt();

        if (answer == trueAnswer) {
            System.out.println("Верно! Монстр побежден!\nНЕЕЕЕЕЕЕЕЕЕЕЕТ! — монстр выкрикнул последние слова");
            return true;
        } else {
            System.out.println("Неверно! Монстр отнимает у тебя одну единицу жизни");
            return false;
        }
    }

    @Override
    String getSymbol() {
        return "Мб";
    }
}
