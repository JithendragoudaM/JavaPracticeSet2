package PracticeSet2;

//49. Write a Program to Check Given Number is a Palindrome or Not

import java.util.Scanner;

public class _49th_Palidrome_Number {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.print("Enter a number:");
	int num=sc.nextInt();
	int origin=num;
	int reverse=0;	
	while(num>0) {
		int lastDigit=num%10;
		reverse=reverse*10+lastDigit;
		num/=10;
		
	}
	if(reverse==origin) 
		System.out.println(origin+" is a polidrome number ");
	
	else
		System.out.println(origin+" is not a polidrome number ");
	sc.close();
}
}
