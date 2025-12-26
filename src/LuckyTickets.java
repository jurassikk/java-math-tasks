public class LuckyTickets {
    public static long countLuckyTickets() {
        long count = 0;
        for (int i = 1; i <= 999999; i++) {
            int n = i;
            int x = n / 100000 % 10;
            int y = n / 10000 % 10;
            int z = n / 1000 % 10;
            int m = n / 100 % 10;
            int nDigit = n / 10 % 10;  // n в xyzmnk
            int k = n % 10;

            if (x + y + z == m + nDigit + k) {
                count++;
            }
        }
        return count;
    }
}