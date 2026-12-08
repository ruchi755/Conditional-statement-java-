
package Square;

// Import Scanner class to accept input from the user
import java.util.Scanner;

public class Square {

    public static void main(String[] args) {

        // Create Scanner object to take input from keyboard
        Scanner sc = new Scanner(System.in);

        // Ask the user to enter a number
        System.out.print("Enter a number: ");

        // Accept an integer number from the user
        int num = sc.nextInt();

        // Check whether the number is even
        // % is the modulus operator, which gives the remainder
        if (num % 2 == 0) {

            // Calculate the square of the number
            int square = num * num;

            // Display the even number and its square
            System.out.println("The number is even. Its square is: " + square);
        }

        // Close Scanner object
        sc.close();
    }
}
