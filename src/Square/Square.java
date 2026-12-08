package Square;

import java.util.Scanner;

public class Square {

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter a number: ");
	        int num = sc.nextInt();

	        if (num % 2 == 0) {
	            int square = num * num;
	            System.out.println("The number is even. Its square is: " + square);
	        }

	        sc.close();
	    }
}
