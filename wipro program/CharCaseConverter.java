import java.util.Scanner;

public class CharCaseConverter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an alphabet character: ");
        char ch = sc.next().charAt(0); // Read first character of input

        if (Character.isLowerCase(ch)) {
            char upper = Character.toUpperCase(ch);
            System.out.println(ch + "->" + upper);
        } else if (Character.isUpperCase(ch)) {
            char lower = Character.toLowerCase(ch);
            System.out.println(ch + "->" + lower);
        } else {
            System.out.println("Invalid input. Please enter an alphabet character.");
        }
    }
}
