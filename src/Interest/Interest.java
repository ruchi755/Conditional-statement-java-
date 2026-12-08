package Interest;

import java.util.Scanner;

public class Interest {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your age: ");
        int age = scanner.nextInt();

        System.out.print("Enter your gender (M/F): ");
        char gender = scanner.next().charAt(0);

        double interestRate = 0.0;
 
        if (age < 60) {
            interestRate = 5.0;
        } else if (age > 60) {
            if (gender == 'M' || gender == 'm') {
                interestRate = 9.0;
            } else if (gender == 'F' || gender == 'f') {
                interestRate = 9.5;
            } else {
                System.out.println("Invalid gender entered.");
                scanner.close();
                return;
            }
        } else {
           
            System.out.println("No specific interest rate defined for age 60.");
            scanner.close();
            return;
        }

        System.out.println("Applicable Rate of Interest: " + interestRate + "%");

        scanner.close();
    }
}
