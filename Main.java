package work_2;

public class Main {
    public static void main(String[] args) {
        // ---------- Завдання 7 ----------
        double a = -3.45, b = 2.34, c = 1.45, d = 0.83;
        double y7 = Math.pow(4 * Math.cosh(Math.sqrt(Math.abs(a) / b) + 3 * Math.acos(d)), c);
        System.out.printf("Завдання 7 (a=%.4f, b=%.2f, c=%.2f, d=%.2f): %.10f%n", a, b, c, d, y7);

        // ---------- Завдання 8 ----------
        a = 0.345; b = -2.25; c = 2.65; d = 3.99;
        double y8 = 5 * a / Math.sin(a) + Math.sqrt(Math.tanh(Math.abs(b) * c) / Math.log(d));
        System.out.printf("Завдання 8 (a=%.3f, b=%.2f, c=%.2f, d=%.2f): %.10f%n", a, b, c, d, y8);

        // ---------- Завдання 9 ----------
        a = -2.98; b = 5.55; c = 0.045; d = 0.129;
        double y9 = (Math.sin(Math.abs(a)) + Math.cos(Math.sqrt(b)))
                / (2 * Math.tan(c) + Math.exp(d));
        System.out.printf("Завдання 9 (a=%.2f, b=%.2f, c=%.3f, d=%.3f): %.10f%n", a, b, c, d, y9);
    }
}
