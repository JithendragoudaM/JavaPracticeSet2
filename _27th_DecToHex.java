package PracticeSet2;

import java.util.Scanner;

//27. Write a program to convert Decimal to Hexadecimal number system

public class _27th_DecToHex {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.print("Enter a decimal number:");
	int dec=sc.nextInt();
	String hex="";
	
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
	System.out.println(hex);
	sc.close();
	// System.out.println((char)('A'+(2)));
	}
	
	
}

