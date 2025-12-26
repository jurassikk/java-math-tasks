public class CubicRoot {
    public static double findRoot(double precision) {
        double left = -1.0;
        double right = 0.0;

        while (right - left > precision) {
            double mid = (left + right) / 2.0;
            double value = mid * mid * mid + mid + 1;

            if (value > 0) {
                right = mid;
            } else {
                left = mid;
            }
        }
        return (left + right) / 2.0;
    }
}