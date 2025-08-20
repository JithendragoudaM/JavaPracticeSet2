package PracticeSet2;

import java.util.Scanner;

//16. write a program to sum of its Digits
public class _16th_Sum_of_given_digit {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter a number");
	int num=sc.nextInt();
	int sum=0;
	while(num>0) {
		int rem=num%10;
		sum=sum+rem;
		num=num/10;
		
	}System.out.println(sum);
	sc.close();
}
}
