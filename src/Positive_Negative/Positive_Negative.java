
package Positive_Negative;

// Import Scanner class to accept input from the user
import java.util.Scanner;

public class Positive_Negative {

    public static void main(String args[]) {

        // Create Scanner object to take input from keyboard
        Scanner sc = new Scanner(System.in);

        // Ask the user to enter a number
        System.out.print("Enter a number: ");

        // Accept an integer number from the user
        int num = sc.nextInt();

        // Check whether the number is greater than 7
        if (num > 7) {

            // Calculate the cube of the number
            int cube = num * num * num;

            // Display the cube of the number
            System.out.println("Cube: " + cube);

        }

        // Check whether the number is less than 7
        else if (num < 7) {

            // Calculate the square of the number
            int square = num * num;

            // Display the square of the number
            System.out.println("Square: " + square);

        }

        // Close Scanner object
        sc.close();
    }
}
