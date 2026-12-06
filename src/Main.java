import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        RpnCalculator calculator = new RpnCalculator();
        System.out.println("Введите выражение в обратной польской нотации:");
        String expression = scanner.nextLine();
        try {
            double result = calculator.calculate(expression);
            System.out.println(result);
        } catch (RuntimeException exception) {
            System.out.println("Ошибка: " + exception.getMessage());
        }
        scanner.close();
    }
}
