// Import the Scanner class so we can read user input
import java.util.Scanner;

public class InterestCalculator {

    public static void main(String[] args) {

        // Create a Scanner object to read values from the keyboard
        Scanner input = new Scanner(System.in);

        // Loop counter that will ensure exactly 5 numbers are read
        int count = 0;

        // Variables used to calculate results
        double total = 0.0;
        double max = 0.0;
        double min = 0.0;

        // Introductory program message
        System.out.println("This program reads 5 floating-point values and computes statistics.");
        System.out.println("Please enter 5 numbers, pressing Enter after each one.");

        // While-loop ensures the body runs until count reaches 5
        while (count < 5) {

            // Prompt user for the next value
            System.out.print("Enter value #" + (count + 1) + ": ");

            // Input validation:
            // If the user enters something that is not a number, ask again until valid
            while (!input.hasNextDouble()) {
                System.out.print("Invalid input. Please enter a numeric value: ");
                input.next(); // discard invalid input so the loop can continue
            }

            // Read the numeric value
            double value = input.nextDouble();

            // Initialize max and min with the first input only
            if (count == 0) {
                max = value;
                min = value;
            } else {
                // Update maximum if this value is greater
                if (value > max) {
                    max = value;
                }
                // Update minimum if this value is smaller
                if (value < min) {
                    min = value;
                }
            }

            // Add the current value to the running total
            total += value;

            // Increase count to prevent an endless loop
            count = count + 1;  
        }

        // Compute average
        double average = total / 5.0;

        // Compute interest at 20 percent
        double interest = total * 0.20;

        // Print the results
        System.out.println();
        System.out.println("Results:");
        System.out.println("Total: " + total);
        System.out.println("Average: " + average);
        System.out.println("Maximum: " + max);
        System.out.println("Minimum: " + min);
        System.out.println("Interest on total at 20%: " + interest);

        // Close the Scanner to avoid resource leaks
        input.close();
    }
}