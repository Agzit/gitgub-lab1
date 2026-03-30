import java.util.Scanner;
import java.util.InputMismatchException;

public class past2_3 {
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== ЗАДАЧА 3: ВЫЧИСЛЕНИЕ СУММЫ ===");
        System.out.println("S = 1/a + 1/a² + 1/a⁴ + ... + 1/a^(2n-1)");
        System.out.println();


        double a = getValidatedDouble("Введите значение a (a ≠ 0, |a| > 1): ", true);
        int n = getValidatedInt("Введите количество слагаемых n: ", 1, 100);


        double sumFor = calculateSumFor(a, n);
        double sumWhile = calculateSumWhile(a, n);
        double sumDoWhile = calculateSumDoWhile(a, n);


        System.out.println("\n=== РЕЗУЛЬТАТЫ ===");
        System.out.println("Сумма (цикл for): " + sumFor);
        System.out.println("Сумма (цикл while): " + sumWhile);
        System.out.println("Сумма (цикл do-while): " + sumDoWhile);
        System.out.println();


        if (Math.abs(sumFor - sumWhile) < 1e-10 && Math.abs(sumWhile - sumDoWhile) < 1e-10) {
            System.out.println("✓ Все три метода дали одинаковый результат!");
        } else {
            System.out.println("✗ Результаты различаются (возможна потеря точности)");
        }

        System.out.println("\nИтоговая сумма S = " + sumFor);
    }


    private static double calculateSumFor(double a, int n) {
        double sum = 0;
        int power = 1;

        for (int i = 0; i < n; i++) {
            double term = 1.0 / Math.pow(a, power);
            sum += term;
            System.out.printf("  Шаг %d: 1/a^%d = %.10f\n", i+1, power, term);
            power *= 2;
        }

        return sum;
    }


    private static double calculateSumWhile(double a, int n) {
        double sum = 0;
        int i = 0;
        int power = 1;

        while (i < n) {
            sum += 1.0 / Math.pow(a, power);
            i++;
            power *= 2;
        }

        return sum;
    }


    private static double calculateSumDoWhile(double a, int n) {
        if (n == 0) return 0;

        double sum = 0;
        int i = 0;
        int power = 1;

        do {
            sum += 1.0 / Math.pow(a, power);
            i++;
            power *= 2;
        } while (i < n);

        return sum;
    }


    private static double getValidatedDouble(String prompt, boolean checkA) {
        double value = 0;
        boolean isValid = false;

        while (!isValid) {
            System.out.print(prompt);
            try {
                value = scanner.nextDouble();

                if (checkA) {
                    if (value == 0) {
                        System.out.println("Ошибка: a не может быть равно 0!");
                        continue;
                    }
                    if (Math.abs(value) <= 1) {
                        System.out.println("Предупреждение: при |a| <= 1 ряд может расходиться.");
                        System.out.print("Продолжить? (1 - да, 0 - нет): ");
                        int cont = scanner.nextInt();
                        if (cont == 0) continue;
                    }
                }

                isValid = true;
            } catch (InputMismatchException e) {
                System.out.println("Ошибка! Введите корректное число.");
                scanner.next();
            }
        }

        return value;
    }


    private static int getValidatedInt(String prompt, int min, int max) {
        int value = 0;
        boolean isValid = false;

        while (!isValid) {
            System.out.print(prompt);
            try {
                value = scanner.nextInt();

                if (value >= min && value <= max) {
                    isValid = true;
                } else {
                    System.out.println("Введите число от " + min + " до " + max);
                }
            } catch (InputMismatchException e) {
                System.out.println("Ошибка! Введите целое число.");
                scanner.next();
            }
        }

        return value;
    }
}