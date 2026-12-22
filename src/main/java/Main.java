import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    private static final int MIN_SPEED = 1;
    private static final int MAX_SPEED = 250;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Race race = new Race();

        for (int i = 1; i <= 3; i++) {
            System.out.println("Введите название " + i + "-й машины: ");
            String name = scanner.next();
            int speed;
            while (true) {
                System.out.println("Введите скорость " + i + "-й машины: ");
                try {
                    speed = scanner.nextInt();
                } catch (InputMismatchException e) {
                    scanner.next();
                    System.out.println("Введите целое число!");
                    continue;
                }
                if (MIN_SPEED <= speed && speed <= MAX_SPEED) {
                    break;
                }
                System.out.println("Скорость должна быть от " + MIN_SPEED + " до " + MAX_SPEED + "!");
            }

            Cars car = new Cars(name, speed);
            race.getLeader(car.speed, car.name);
        }

        System.out.println("Самая быстрая машина - это " + race.leader + " со скоростью: "
                + (race.distance / Race.RACE_DURATION_HOURS));
    }
}
