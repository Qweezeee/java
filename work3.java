package work_3;
import java.util.Locale;
import java.util.Scanner;

public class work3 {



    // Задача 3:
    public static double task3(double z, int k) {
        double s = 0.0;
        for (int i = 1; i <= k; i++) {
            double term1 = 1.0 / Math.sqrt(z * i);
            double term2 = Math.tan((double) k / i);
            s += term1 + term2;
        }
        return s;
    }

    // Задача 8:
    public static double task8(double t, int n, int l) {
        double factor = (l % 2 != 0) ? (1.0 / t) : (1.0 / Math.sqrt(t));
        double sum = 0.0;
        for (int i = 1; i <= n; i++) sum += factor * i;
        return sum;
    }

    // Задача 13:
    public static Result task13(double eps) {
        double sum = 0.0;
        int i = 1;
        double term = -1.0;
        int used = 0;
        while (Math.abs(term) >= eps) {
            sum += term;
            used++;
            i++;
            term = -term / i;
        }
        double ref = Math.exp(-1.0) - 1.0;
        return new Result(sum, used, ref);
    }

    public static class Result {
        public final double value;
        public final int termsUsed;
        public final double reference;
        public Result(double value, int termsUsed, double reference) {
            this.value = value; this.termsUsed = termsUsed; this.reference = reference;
        }
    }


    // Помилки
    public static String validateTask3(double z, int k) {
        if (k >= 15) return "k має бути < 15.";
        if (k < 1)   return "k має бути додатнім цілим.";
        if (z <= 0)  return "z має бути > 0, інакше √(z*i) не є дійсним числом.";
        return null;
    }

    public static String validateTask8(double t, int n, int l) {
        if (n < 0)   return "n має бути ≥ 0.";
        if (l % 2 != 0) {
            if (t == 0) return "для непарного l значення t не може дорівнювати 0.";
        } else { // парне
            if (t <= 0) return "для парного l потрібно t > 0.";
        }
        return null;
    }

    public static String warningTask13(double eps) {
        if (eps >= 1)
            return "eps занадто велике — |наступний член| вже < eps.";
        return null;
    }

    public static String validateTask13(double eps) {
        if (eps <= 0) return "eps має бути > 0.";
        return null;
    }


    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        // --- Задача 3 ---
        System.out.println("=== Задача 3 ===");
        System.out.print("z (>0): "); double z = sc.nextDouble();
        System.out.print("k (ціле, < 15): "); int k = sc.nextInt();
        String e3 = validateTask3(z, k);
        if (e3 != null) {
            System.out.println("Помилка: " + e3);
        } else {
            System.out.printf("S = %.10f%n%n", task3(z, k));
        }

        // --- Задача 8 ---
        System.out.println("=== Задача 8 ===");
        System.out.print("t: "); double t = sc.nextDouble();
        System.out.print("n (ціле): "); int n = sc.nextInt();
        System.out.print("l (ціле): "); int l = sc.nextInt();
        String e8 = validateTask8(t, n, l);
        if (e8 != null) {
            System.out.println("Помилка: " + e8);
        } else {
            System.out.printf("x(t,n,l) = %.10f%n%n", task8(t, n, l));
        }

        // --- Задача 13 ---
        System.out.println("=== Задача 13 ===");
        System.out.print("eps (>0): "); double eps = sc.nextDouble();
        String e13 = validateTask13(eps);
        if (e13 != null) {
            System.out.println("Помилка: " + e13);
        } else {
            String warn = warningTask13(eps);
            if (warn != null) System.out.println(warn);
            Result r = task13(eps);
            System.out.printf("Сума ряду = %.12f; доданків використано: %d%n", r.value, r.termsUsed);
        }
    }
}
