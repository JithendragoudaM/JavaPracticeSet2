package PracticeSet2;

import java.util.Scanner;

//39. Write a program to check Strong numbers or Not

public class _39th_Strog_Number_Checker {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter a number:");
	int n=sc.nextInt();
	int num=n;
	int sum=0;
	int prod=1;
	int temp=0;
	while (n>0) {
		temp=n%10;
		for(int j=1; j<=temp; j++) {
			prod*=j;
		}
		sum=sum+prod;
		prod=1;
		n=n/10;
	}
	System.out.println("Sum of each digit's factorial value is "+sum);
	if(sum==num)
		System.out.println("Hence, it is a strong number");
	else
		System.out.println("Hence, it is not a strong number");
	
	sc.close();
}
}
