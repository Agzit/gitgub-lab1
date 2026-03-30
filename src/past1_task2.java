import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;

public class past1_task2 {

    public static void main(String[] args) {

        float aFloat = 1000.0f;
        float bFloat = 0.0001f;

        double aDouble = 1000.0;
        double bDouble = 0.0001;

        BigDecimal aBig = new BigDecimal("1000");
        BigDecimal bBig = new BigDecimal("0.0001");

        System.out.println("=== ВЫЧИСЛЕНИЕ ВЫРАЖЕНИЯ ===");
        System.out.println("Выражение: ((a-b)² - (a² - 2ab)) / b²");
        System.out.println("a = 1000, b = 0.0001");
        System.out.println();

        float resultFloat = computeFloat(aFloat, bFloat);
        System.out.println("Результат (float): " + resultFloat);
        System.out.println("Отклонение от 1: " + (resultFloat - 1.0f));
        System.out.println();

        double resultDouble = computeDouble(aDouble, bDouble);
        System.out.println("Результат (double): " + resultDouble);
        System.out.println("Отклонение от 1: " + (resultDouble - 1.0));
        System.out.println();

        BigDecimal resultBig = computeBigDecimal(aBig, bBig);
        System.out.println("Результат (BigDecimal): " + resultBig);
        System.out.println("Отклонение от 1: " + resultBig.subtract(BigDecimal.ONE));
        System.out.println();

        // Комментарий по результатам:
        System.out.println("=== КОММЕНТАРИЙ ПО РЕЗУЛЬТАТАМ ===");
        System.out.println("Теоретическое значение: 1");
        System.out.println();
        System.out.println("Проблема: при вычислении (a-b)² и (a²-2ab) происходит");
        System.out.println("вычитание очень близких чисел, что приводит к потере");
        System.out.println("точности (катастрофическая отмена).");
        System.out.println();
        System.out.println("float (7-8 значащих цифр): большая погрешность");
        System.out.println("double (15-16 значащих цифр): меньшая погрешность");
        System.out.println("BigDecimal: точное вычисление без потерь");
    }

    private static float computeFloat(float a, float b) {
        float numerator = (float)(Math.pow(a - b, 2) - (Math.pow(a, 2) - 2 * a * b));
        float denominator = (float)Math.pow(b, 2);
        return numerator / denominator;
    }

    private static double computeDouble(double a, double b) {
        double numerator = Math.pow(a - b, 2) - (Math.pow(a, 2) - 2 * a * b);
        double denominator = Math.pow(b, 2);
        return numerator / denominator;
    }

    private static BigDecimal computeBigDecimal(BigDecimal a, BigDecimal b) {
        MathContext mc = new MathContext(50, RoundingMode.HALF_UP);

        BigDecimal aMinusB = a.subtract(b, mc);
        BigDecimal numerator = aMinusB.pow(2, mc)
                .subtract(a.pow(2, mc).subtract(a.multiply(b, mc).multiply(BigDecimal.valueOf(2), mc)), mc);

        BigDecimal denominator = b.pow(2, mc);

        return numerator.divide(denominator, mc);
    }
}