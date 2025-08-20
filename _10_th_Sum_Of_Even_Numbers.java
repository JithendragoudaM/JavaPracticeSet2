package PracticeSet2;

import java.util.Scanner;

//Write a program to find sum of all even numbers between 1 to n

public class _10_th_Sum_Of_Even_Numbers {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter the last number until which do you want to sum the Even numbers: ");
	int n=sc.nextInt();
	int sum=0;
	
	for(int i=1; i<=n; i++) {
			if(i%2==0) {
				sum=sum+i;
			}
			}
		System.out.println("The sum of Even numbers from 1 to "+n+" is "+sum);
	
	sc.close();
	
			
}
}
