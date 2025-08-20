package PracticeSet2;

import java.util.Scanner;

//42. Write a Program to check perfect numbers or Not

public class _42nd_PerfertNumber_checker {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter a number: ");
	int num=sc.nextInt();
	int sum=0;
	for(int i=1; i<=num/2; i++){    // we can use Math.sqrt(num) to reduce unnecessary iteration
		
			if(num%i==0) {
				sum+=i;
			}
		}
	if(sum==num) {
		System.out.println(num+" is a perfect number");
	}
	else {
		System.out.println(num+" is not a perfect number");
	}
	sc.close();
}
}
