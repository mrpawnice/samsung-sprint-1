import java.util.*;

public class BigMonster extends Monster {
    BigMonster(Coordinate coordinate) {
        super(coordinate);
    }

    @Override
    boolean generateTask(int difficulty) {
        int range = 5 * difficulty;
        System.out.println("\nСыграем в угадай число! — монстр достал калькулятор");
        if (difficulty <= 0) {
            range = 100;
            System.out.println("Хитрец! Решил обойти систему? ТОГДА УГАДЫВАЙ ЧИСЛО ОТ 1 ДО " + range + "!");
        } else {
            System.out.println("Я загадал число от 1 до " + range);
        }
        System.out.println("У тебя 3 попытки. Подскажу: больше/меньше.\n");

        int secret = InputHelper.RANDOM.nextInt(range) + 1;
        int attempts = 3;

        while (attempts > 0) {
            System.out.print("Попыток осталось: " + attempts + ". Твой вариант: ");
            int guess = InputHelper.SCANNER.nextInt();

            if (guess == secret) {
                System.out.println("ААААААААА! Ты угадал! — монстр исчезает");
                return true;
            } else if (guess < secret) {
                System.out.println("Моё число БОЛЬШЕ!");
            } else {
                System.out.println("Моё число МЕНЬШЕ!");
            }
            attempts--;
        }

        System.out.println("ХА! Загаданное число было: " + secret);
        System.out.println("Монстр отнимает у тебя одну единицу жизни");
        return false;
    }

    @Override
    String getSymbol() {
        return "Мб";
    }
}
