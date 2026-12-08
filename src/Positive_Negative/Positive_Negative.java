package Positive_Negative;

import java.util.Scanner; 

public class Positive_Negative {
	public static void main(String args[]) {

		        Scanner sc = new Scanner(System.in);
		        System.out.print("Enter a number: ");
		        int num = sc.nextInt();

		        if (num > 7) {
		            int cube = num * num * num;
		            System.out.println("Cube: " + cube);
		        } else if (num < 7) {
		            int square = num * num;
		            System.out.println("Square: " + square);
		        }

		        sc.close();
		    }        
	}
