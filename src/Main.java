public class Main {
    public static void main(String[] args) {
        // Задача 1: счастливые билеты
        System.out.println("1. Количество счастливых билетов: " + LuckyTickets.countLuckyTickets());

        // Задача 2: площадь на отрезке [0, 1]
        double area = AreaUnderCurve.calculateArea(0.0, 1.0, 100000);
        System.out.printf("2. Площадь под графиком f(x) = x³ + x + 1 на [0,1]: %.6f%n", area);

        // Задача 3: корень уравнения
        double root = CubicRoot.findRoot(0.000001);
        System.out.printf("3. Корень уравнения x³ + x + 1 = 0: %.8f%n", root);
    }
}