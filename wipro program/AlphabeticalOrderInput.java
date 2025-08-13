import java.util.Scanner;

public class AlphabeticalOrderInput {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Get two characters from user
        System.out.print("Enter first character: ");
        char ch1 = scanner.next().charAt(0);

        System.out.print("Enter second character: ");
        char ch2 = scanner.next().charAt(0);

        // Display characters in alphabetical order
        if (ch1 < ch2) {
            System.out.println(ch1 + ", " + ch2);
        } else {
            System.out.println(ch2 + ", " + ch1);
        }

        scanner.close();
    }
}
