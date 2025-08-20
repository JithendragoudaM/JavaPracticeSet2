package PracticeSet2;

import java.util.Scanner;

// 14. Write a program to find the value of one number raised to the power of another

public class _14th_PowerOf {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.print("Enter the base number: ");
	int b = sc.nextInt();
	System.out.print("Enter a value for power: ");
	int p=sc.nextInt();
	int res=b;
	for(int i=1;i<p;i++) {
		res=res*b;
		
	}
	System.out.println(b+" to the power of "+p+"="+res);
	sc.close();
}
}
