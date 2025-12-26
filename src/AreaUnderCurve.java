public class AreaUnderCurve {
    public static double calculateArea(double a, double b, int steps) {
        if (a >= b) {
            throw new IllegalArgumentException("a должно быть меньше b");
        }
        if (steps <= 0) {
            throw new IllegalArgumentException("steps должно быть положительным");
        }

        double width = (b - a) / steps;
        double area = 0.0;

        for (int i = 0; i < steps; i++) {
            double x = a + i * width;  // левая точка интервала
            area += (x * x * x + x + 1) * width;
        }
        return area;
    }
}