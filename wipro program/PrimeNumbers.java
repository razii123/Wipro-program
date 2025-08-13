public class PrimeNumbers {
    public static void main(String[] args) {
        System.out.println("Prime numbers between 10 and 99 are:");

        for (int num = 10; num <= 99; num++) {
            if (isPrime(num)) {
                System.out.print(num + " ");
            }
        }
    }

    // Method to check if a number is prime
    public static boolean isPrime(int n) {
        if (n <= 1)
            return false;

        for (int i = 2; i <= n / 2; i++) {
            if (n % i == 0)
                return false;
        }

        return true;
    }
}
