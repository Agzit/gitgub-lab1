import java.util.Scanner;
import java.util.InputMismatchException;

public class part2_12 {
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean continueWork = true;


        do {
            displayMenu();
            int choice = getValidatedInt(1, 3);

            switch (choice) {
                case 1:
                    task1();
                    break;
                case 2:
                    task2();
                    break;
                case 3:
                    continueWork = false;
                    System.out.println("Работа завершена.");
                    break;
            }

            if (continueWork) {
                System.out.print("\nПродолжить работу? (1 - Да, 0 - Нет): ");
                int cont = getValidatedInt(0, 1);
                if (cont == 0) continueWork = false;
            }
        } while (continueWork);
    }

    private static void displayMenu() {
        System.out.println("\n========== ЧАСТЬ 2: ОПЕРАТОРЫ ЯЗЫКА JAVA ==========");
        System.out.println("1. Задача 1: Сумма элементов с четными номерами");
        System.out.println("2. Задача 2: Номер минимального элемента (до 0)");
        System.out.println("3. Выход");
        System.out.print("Выберите задачу: ");
    }


    private static int getValidatedInt(int min, int max) {
        int value = 0;
        boolean isValid = false;
        while (!isValid) {
            try {
                value = scanner.nextInt();
                if (value >= min && value <= max) {
                    isValid = true;
                } else {
                    System.out.print("Введите число от " + min + " до " + max + ": ");
                }
            } catch (InputMismatchException e) {
                System.out.print("Ошибка! Введите целое число: ");
                scanner.next();
            }
        }
        return value;
    }


    private static int getAnyInt() {
        int value = 0;
        boolean isValid = false;
        while (!isValid) {
            try {
                value = scanner.nextInt();
                isValid = true;
            } catch (InputMismatchException e) {
                System.out.print("Ошибка! Введите целое число: ");
                scanner.next();
            }
        }
        return value;
    }

    /**
     * Задача 1: Сумма элементов с четными номерами
     * Использует цикл FOR
     */
    private static void task1() {
        System.out.println("\n--- ЗАДАЧА 1 ---");
        System.out.print("Введите количество элементов (n): ");
        int n = getValidatedInt(1, 1000); // Ограничим для удобства

        int sum = 0;
        System.out.println("Введите " + n + " чисел по очереди:");


        for (int i = 1; i <= n; i++) {
            System.out.print("Элемент №" + i + ": ");
            int num = getAnyInt();


            if (i % 2 == 0) {
                sum += num;
            }
        }

        System.out.println("Сумма элементов с четными номерами: " + sum);
    }

    /**
     * Задача 2: Номер минимального элемента
     * Использует цикл DO-WHILE
     */
    private static void task2() {
        System.out.println("\n--- ЗАДАЧА 2 ---");
        System.out.println("Вводите числа. Ввод 0 завершает последовательность.");

        int min = Integer.MAX_VALUE;
        int minIndex = -1;
        int currentIndex = 1;
        int num;

        do {
            System.out.print("Число №" + currentIndex + ": ");
            num = getAnyInt();

            if (num == 0) {
                break;
            }

            if (num < min) {
                min = num;
                minIndex = currentIndex;
            }

            currentIndex++;
        } while (true);

        if (minIndex != -1) {
            System.out.println("Минимальный элемент: " + min);
            System.out.println("Его номер в последовательности: " + minIndex);
        } else {
            System.out.println("Последовательность пуста (введен только 0).");
        }
    }
}