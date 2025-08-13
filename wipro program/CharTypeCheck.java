public class CharTypeCheck {

    public static void main(String[] args) {
        // Initialize a character
        char ch = 'r';  // You can change this to test with other characters

        // Check the type of character
        if ((ch >= 'A' && ch <= 'Z') || (ch >= 'a' && ch <= 'z')) {
            System.out.println("Alphabet");
        } else if (ch >= '0' && ch <= '9') {
            System.out.println("Digit");
        } else {
            System.out.println("Special Character");
        }
    }
}
