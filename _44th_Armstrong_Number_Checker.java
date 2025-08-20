package PracticeSet2;

import java.util.Scanner;

//44. Write a Program to check Armstrong numbers or Not

public class _44th_Armstrong_Number_Checker {
public static void main(String[] args) {
	Scanner sc= new Scanner(System.in);
	System.out.print("Enter a number: ");
	int num=sc.nextInt();
	int org=num;
	int sum=0;
	int digit=String.valueOf(num).length();
	while(num>0) {
		int rem=num%10;
		sum+=Math.pow(rem, digit);
		num/=10;
	}
	if(sum==org) {
		System.out.print(org+" is an armstrong number");
	}
	else
		System.out.println(org+" is not an armstrong number");
	sc.close();
	}
}
