package PracticeSet2;

import java.util.Scanner;

//28. Write a program to convert Decimal to Octal number system


public class _28th_DecToOct {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.print("Enter a decimal number: ");
	int dec=sc.nextInt();
	int origin=dec;
	int oct=0;
	int temp=1;
	while(dec>0) {
		int rem=dec%8;
		oct+=temp*rem;
		dec/=8;
		temp*=10;
	}
	System.out.println("Equivalent octal number for decimal number "+origin+" is "+oct);
	sc.close();
}
}
