package PNN;

import java.util.Scanner;

public class PNN {
	public static void main(String args[]) {

		        Scanner scanner = new Scanner(System.in);

		        System.out.print("Enter a number: ");
		        double number = scanner.nextDouble();

		        if (number > 0) {
		            System.out.println(number + " is a Positive number.");
		        } else if (number < 0) {
		            System.out.println(number + " is a Negative number.");
		        } else {
		            System.out.println(number + " is a Neutral number (Zero).");
		        }
       
		        scanner.close();
		    }
}
