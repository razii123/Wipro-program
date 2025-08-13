public class ArraySumAverage {
    public static void main(String[] args) {
        // Initialize an integer array
        int[] numbers = {10, 20, 30, 40, 50};

        int sum = 0;
        double average;

        // Calculate the sum
        for (int num : numbers) {
            sum += num;
        }

        // Calculate the average
        average = (double) sum / numbers.length;

        // Print the results
        System.out.println("Sum of array elements: " + sum);
        System.out.println("Average of array elements: " + average);
    }
}
