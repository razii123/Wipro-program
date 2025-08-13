public class InterestCalculator {

    public static void main(String[] args) {
        // Check if exactly two arguments are passed
        if (args.length != 2) {
            System.out.println("Please provide gender and age as command line arguments.");
            return;
        }

        String gender = args[0];
        int age = Integer.parseInt(args[1]);

        if (gender.equalsIgnoreCase("Female")) {
            if (age >= 1 && age <= 58) {
                System.out.println("Interest Rate: 8.2%");
            } else if (age >= 59 && age <= 100) {
                System.out.println("Interest Rate: 9.2%");
            } else {
                System.out.println("Invalid age");
            }
        } else if (gender.equalsIgnoreCase("Male")) {
            if (age >= 1 && age <= 58) {
                System.out.println("Interest Rate: 8.4%");
            } else if (age >= 59 && age <= 100) {
                System.out.println("Interest Rate: 10.5%");
            } else {
                System.out.println("Invalid age");
            }
        } else {
            System.out.println("Invalid gender");
        }
    }
}
