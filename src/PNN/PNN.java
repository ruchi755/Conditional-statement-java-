
package PNN;

// Import Scanner class to accept input from the user
import java.util.Scanner;

public class PNN {

    public static void main(String args[]) {

        // Create Scanner object to take input from keyboard
        Scanner scanner = new Scanner(System.in);

        // Ask the user to enter a number
        System.out.print("Enter a number: ");

        // Accept a decimal or whole number from the user
        double number = scanner.nextDouble();

        // Check whether the number is greater than zero
        if (number > 0) {

            // Display Positive number
            System.out.println(number + " is a Positive number.");

        }

        // Check whether the number is less than zero
        else if (number < 0) {

            // Display Negative number
            System.out.println(number + " is a Negative number.");

        }

        // If both conditions are false, the number is zero
        else {

            // Display Zero (Neutral number)
            System.out.println(number + " is a Neutral number (Zero).");

        }

        // Close Scanner object
        scanner.close();
    }
}
