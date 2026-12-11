public class problem3 {

    public static long productDigits(long n) {

        long product = 1;

        while (n > 0) {
            product *= (n % 7) + 1;
            n /= 7;
        }

        return product;
    }

    public static long countNotDivisible(long n) {

        if (n == 0) {
            return 0;
        }

        long q = n / 7;
        long r = n % 7;

        return 28 * countNotDivisible(q)
                + (r * (r + 1) / 2) * productDigits(q);
    }

    public static void main(String[] args) {

        long rows = 1000000000L;

        System.out.println(countNotDivisible(rows));
    }
}