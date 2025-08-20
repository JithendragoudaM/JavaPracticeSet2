package PracticeSet2;

import java.util.Scanner;

//15. write a program to reverse the given Digits

public class _15th_Revers_Given_Digit {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter a value:");
	int val=sc.nextInt();
	
	int rev=0;
	while(val>0) {
		int rem=val%10;
		rev=rev*10+rem;
		val=val/10;
	}System.out.println(rev);
	
	sc.close();
}
}
