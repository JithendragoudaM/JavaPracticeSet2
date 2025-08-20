package PracticeSet2;

import java.util.Scanner;

//9. Write a program to find sum of all natural numbers between 1 to n

public class _9th_Sum_Of_Natural_Numbers {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter the last number until which do you want to sum the natural numbers: ");
	int n=sc.nextInt();
	int sum=0;
	if(n>0) {
		for(int i=1; i<=n; i++) {
			sum=sum+i;
			}
		System.out.println("The sum of natural numbers from 1 to "+n+" is "+sum);
	}
	sc.close();
}
}
