package Grade;

import java.util.Scanner;

public class Grade {

	 public static void main(String args[])
	 {
	  Scanner sc = new Scanner(System.in);
	  int a,b,c,d,total,per;

	  System.out.println("Enter 5 subject marks:");
	  a=sc.nextInt();
	  b=sc.nextInt();
	  c=sc.nextInt();
	  d=sc.nextInt();

	  total=a+b+c+d;
	  per=total/5;

	  System.out.println("Percentage = "+per);

	  switch(per/10)
	  {
	   case 10:
	   case 9: System.out.println("Grade A"); break;
	   case 8: System.out.println("Grade B"); break;
	   case 7: System.out.println("Grade C"); break;
	   case 6: System.out.println("Grade D"); break;
	   case 5: System.out.println("Grade E"); break;
	   default: System.out.println("Fail");
	  }
	 }
	}


