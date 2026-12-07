package practice22;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Сначала прогоняем все тесты
        RPNCalculatorTest.main(args);

        System.out.println("\nДемонстрация работы RPN-калькулятора");
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.print("\nВведите RPN-выражение (или 'exit'): ");
            String line = sc.nextLine().trim();
            if (line.equalsIgnoreCase("exit")) break;
            try {
                double result = RPNCalculator.evaluate(line);
                System.out.println("Результат: " + result);
            } catch (Exception e) {
                System.out.println("Ошибка: " + e.getMessage());
            }
        }
        sc.close();
    }
}
