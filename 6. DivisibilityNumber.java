import java.util.Scanner;

public class EquationSolver {
    // Функция f(x) с учетом изменений
    public static double f(double x, double a) {
        if (a > 0) {
            return 2 * a * x + Math.abs(a - 1);
        } else {
            return Math.exp(x) / Math.sqrt(1 + a * a) - 1;
        }
    }

    // Метод бисекции для нахождения корня
    public static double bisectionMethod(double a, double xLeft, double xRight, double tolerance) {
        double fLeft = f(xLeft, a);
        double fRight = f(xRight, a);

        // Проверка на разные знаки функции на концах интервала
        if (fLeft * fRight > 0) {
            System.out.println("Функция имеет одинаковые знаки на обоих концах интервала.");
            return Double.NaN;  // Нет корня
        }

        // Метод бисекции
        while ((xRight - xLeft) / 2 > tolerance) {
            double midpoint = (xLeft + xRight) / 2;
            double fMid = f(midpoint, a);

            if (fMid == 0) {
                return midpoint; // Найден корень
            } else if (fLeft * fMid < 0) {
                xRight = midpoint; // Корень находится между xLeft и midpoint
            } else {
                xLeft = midpoint; // Корень находится между midpoint и xRight
            }
        }

        return (xLeft + xRight) / 2;  // Приближенный корень
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Ввод значения для a
        System.out.print("Введите значение для a: ");
        double a = scanner.nextDouble();

        double xLeft = -10;   // левая граница интервала
        double xRight = 10;   // правая граница интервала
        double tolerance = 1e-6;  // точность

        double root = bisectionMethod(a, xLeft, xRight, tolerance);
        if (!Double.isNaN(root)) {
            System.out.println("Корень уравнения: " + root);
        }
    }
}
