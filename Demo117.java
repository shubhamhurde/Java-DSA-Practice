// Print all prime digits in a number N
class Demo117 {
    public static void main(String[] args) {
        int n = 123456789;

        while (n != 0) {
            int digit = n % 10;
            boolean isPrime = digit > 1; // 0 and 1 are not prime

            for (int i = 2; i <= digit / 2; i++) {
                if (digit % i == 0) {
                    isPrime = false;
                    break;
                }
            }

            if (isPrime) {
                System.out.print(digit + " ");
            }
            n /= 10;
        }
    }
}