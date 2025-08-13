public class LastDigitCheck {

    public static boolean lastDigit(int a, int b) {
        // Check if the last digits are the same
        return (a % 10) == (b % 10);
    }

    public static void main(String[] args) {
        // Sample test cases
        System.out.println(lastDigit(7, 17));    // true
        System.out.println(lastDigit(6, 17));    // false
        System.out.println(lastDigit(3, 113));   // true
    }
}
