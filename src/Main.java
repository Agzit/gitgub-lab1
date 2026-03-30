import java.util.Scanner;
import java.util.InputMismatchException;

class LaboratoryWork1 {
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean exit = false;

        while (!exit) {
            displayMenu();
            int choice = getValidatedIntInput(1, 2);

            switch (choice) {
                case 1:
                    task1();
                    break;
                case 2:
                    exit = true;
                    System.out.println("Программа завершена.");
                    break;
            }
        }
    }

    private static void displayMenu() {
        System.out.println("\n========== ЛАБОРАТОРНАЯ РАБОТА №1 ==========");
        System.out.println("МЕНЮ:");
        System.out.println("1. Задача 1: Проверка принадлежности точки заштрихованной области");
        System.out.println("2. Выход");
        System.out.print("Выберите пункт меню (1-2): ");
    }


    private static int getValidatedIntInput(int min, int max) {
        int value = 0;
        boolean validInput = false;

        while (!validInput) {
            try {
                value = scanner.nextInt();
                if (value >= min && value <= max) {
                    validInput = true;
                } else {
                    System.out.print("Некорректный ввод! Введите число от " + min + " до " + max + ": ");
                }
            } catch (InputMismatchException e) {
                System.out.print("Ошибка! Введите целое число: ");
                scanner.next();
            }
        }
        return value;
    }


    private static double getValidatedDoubleInput() {
        double value = 0;
        boolean validInput = false;

        while (!validInput) {
            try {
                value = scanner.nextDouble();
                validInput = true;
            } catch (InputMismatchException e) {
                System.out.print("Ошибка! Введите корректное число: ");
                scanner.next();
            }
        }
        return value;
    }


    private static void task1() {
        System.out.println("\n====================");
        System.out.println("Проверка принадлежности точки заштрихованной области");
        System.out.println("Область состоит из двух треугольников:");
        System.out.println("  Верхний: вершины (-5,0), (0,5), (5,0)");
        System.out.println("  Нижний: вершины (0,0), (5,0), (0,-7)");

        System.out.print("\nВведите координату X: ");
        double x = getValidatedDoubleInput();

        System.out.print("Введите координату Y: ");
        double y = getValidatedDoubleInput();

        boolean isInside = isPointInShadedArea(x, y);

        System.out.println("\n========== РЕЗУЛЬТАТ ==========");
        System.out.println("Точка (" + x + "; " + y + ")");
        System.out.println("Принадлежит заштрихованной области: " + isInside);


        System.out.println("\n========== ТЕСТИРОВАНИЕ ==========");
        runTests();
    }


    private static boolean isPointInShadedArea(double x, double y) {

        boolean inUpperTriangle = (y >= 0) && (y <= x + 5) && (y <= -x + 5);

        boolean inLowerTriangle = (y <= 0) && (x >= 0) && (y >= (7.0/5.0) * x - 7);

        return inUpperTriangle || inLowerTriangle;
    }


    private static void runTests() {
        System.out.println("Система тестов:");
        System.out.println("---------------");

        // Тестовые точки
        double[][] testPoints = {
                {0, 0},
                {0, 5},
                {-5, 0},
                {5, 0},
                {0, -7},
                {0, 2},
                {-2, 2},
                {2, 2},
                {2, -2},
                {1, -3},
                {3, -3},
                {0, 6},
                {-6, 0},
                {6, 0},
                {0, -8},
                {-2, -2},
                {2.5, 3},
                {4, -1}
        };

        boolean[] expectedResults = {
                true, true, true, true, true,
                true, true, true, true, true, true,
                false, false, false, false, false,
                true, true
        };

        int passedTests = 0;
        int totalTests = testPoints.length;

        for (int i = 0; i < totalTests; i++) {
            double x = testPoints[i][0];
            double y = testPoints[i][1];
            boolean result = isPointInShadedArea(x, y);
            boolean expected = expectedResults[i];
            boolean passed = (result == expected);

            String status = passed ? "✓ PASS" : "✗ FAIL";
            System.out.printf("Тест %2d: точка (%4.1f, %4.1f) -> %5b (ожид: %5b) [%s]%n",
                    i+1, x, y, result, expected, status);

            if (passed) passedTests++;
        }

        System.out.println("---------------");
        System.out.printf("Пройдено тестов: %d из %d (%.1f%%)%n",
                passedTests, totalTests, (passedTests * 100.0 / totalTests));
    }
}