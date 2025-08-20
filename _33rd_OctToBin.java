package PracticeSet2;

import java.util.Scanner;

//33. Write a program to convert Octal to Binary number system

public class _33rd_OctToBin {
public static void main(String[] args) {
	@SuppressWarnings("resource")
	Scanner sc=new Scanner(System.in);
	System.out.print("Please enter octal number:");
	int oct=sc.nextInt();
	int dec=0;
	int pos=0;
	int bin=0;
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
	if(dec==0) {
		System.out.println("binary equivalent value to "+org+" is "+dec);
	}
	else {
		int temp=1;
		while(dec>0) {
			int rem=dec%2;
			bin+=temp*rem;
			temp*=10;;
			dec/=2;
			
		}
	}
	System.out.println("binary equivalent value to "+org+" is "+bin);
	sc.close();
}
}
