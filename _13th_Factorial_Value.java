
package PracticeSet2;

import java.util.Scanner;

// 13. Write a program to find the factorial value of any number

public class _13th_Factorial_Value {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.print("Which number Factorial do you need ?");
	System.out.println();
	
	int f=sc.nextInt();
	int prod=1;
	
	for(int i=1; i<=f;i++ ) {
		prod*=i;
	}
	System.out.print("Factorial Value of "+f+"!"+" is "+prod);
	sc.close();
}
}
