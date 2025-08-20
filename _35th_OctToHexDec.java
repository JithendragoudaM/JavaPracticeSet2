package PracticeSet2;

import java.util.Scanner;

//35. Write a program to convert Octal to Hexadecimal number system

public class _35th_OctToHexDec {
public static void main(String[] args) {
	@SuppressWarnings("resource")
	
	Scanner sc=new Scanner(System.in);
	System.out.print("Enter an octal number: ");
	int oct=sc.nextInt();
	String hex="";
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
	
	while (dec>0) {
		int rem=dec%16;
		if(rem<10) {
		hex=rem+hex;
		}
		else {
			char hexchar=(char)('A'+(rem-10));
			hex=hexchar+hex;
		}
		dec/=16;
		}
	System.out.println("Hexadecimal equivalent value for octal number "+org+" is "+hex);
	sc.close();
	
}
}
