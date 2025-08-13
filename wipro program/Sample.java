import java.util.Scanner;

public class Sample {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Please enter the month in numbers");
            return;
        }

        try {
            int month = Integer.parseInt(args[0]);
            String monthName = getMonthName(month);

            if (monthName != null) {
                System.out.println(monthName);
            } else {
                System.out.println("Invalid month");
            }
        } catch (NumberFormatException e) {
            System.out.println("Please enter the month in numbers");
        }
    }
private static String getMonthName(int month) {
        String[] monthNames = {"January", "February", "March", "April", "May", "June", 
                               "July", "August", "September", "October", "November", "December"};

        if (month >= 1 && month <= 12) {
            return monthNames[month - 1];
        } else {
            return null;
        }
    }
}
