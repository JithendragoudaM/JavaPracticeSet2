package PracticeSet2;

import java.util.Scanner;

//34. Write a program to convert Octal to Decimal number system

public class _34th_OctToDec {
public static void main(String[] args) {
	
	@SuppressWarnings("resource")
	Scanner sc=new Scanner(System.in);
	System.out.print("Please enter octal number:");
	int oct=sc.nextInt();
	int dec=0;
	int pos=0;
	int org=oct;
	while(oct>0) {
		
		int rem=oct%10;
		if(rem>7) {
			System.out.println("You have not entered an octal number, please retry.");
			return;
		}
		dec+=rem*Math.pow(8, pos);
		pos++;
		oct/=10;
	}
	System.out.println("Decimal equivalent number for "+org+" is "+dec);
	sc.close();
}
}
