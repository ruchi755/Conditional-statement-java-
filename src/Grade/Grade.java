
package Grade;

import java.util.Scanner;

public class Grade {

    public static void main(String args[]) {

        // Create Scanner object to accept input from user
        Scanner sc = new Scanner(System.in);

        // Declare variables to store 5 subject marks, total and percentage
        int a, b, c, d, e, total;
        double per;

        // Ask user to enter marks of 5 subjects
        System.out.println("Enter 5 subject marks:");

        // Accept marks from user
        a = sc.nextInt();
        b = sc.nextInt();
        c = sc.nextInt();
        d = sc.nextInt();
        e = sc.nextInt();

        // Calculate total marks of 5 subjects
        total = a + b + c + d + e;

        // Calculate percentage
        per = total / 5.0;

        // Display total marks and percentage
        System.out.println("Total Marks = " + total);
        System.out.println("Percentage = " + per);

        // Check grade using switch statement
        switch ((int) per / 10) {

            case 10:
            case 9:
                System.out.println("Grade A");
                break;

            case 8:
                System.out.println("Grade B");
                break;

            case 7:
                System.out.println("Grade C");
                break;

            case 6:
                System.out.println("Grade D");
                break;

            case 5:
                System.out.println("Grade E");
                break;

            // If percentage is below 50
            default:
                System.out.println("Fail");
        }

        // Close Scanner
        sc.close();
    }
}
