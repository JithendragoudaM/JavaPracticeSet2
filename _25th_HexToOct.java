package PracticeSet2;

import java.util.Scanner;

//25. Write a Program to convert Hexadecimal to Octal number system

public class _25th_HexToOct {
public static void main(String[] args) {
	Scanner sc =new Scanner(System.in);
	System.out.print("Enter Hexadimal number:");
	String hex =sc.next();
	int dec=0;
	int oct=0;
	int temp=1;
	for(int i=hex.length()-1; i>=0; i--) {
		char hexdigit=hex.charAt(i);
		int digit;
		if(hexdigit>='0' && hexdigit<='9') {
			digit=hexdigit-'0';
		}
		else {
			digit=hexdigit-'A'+10;
		}
		dec=dec+digit*temp;
		temp*=16;
	}
	System.out.println("Decimal number equallent to "+hex+" is "+dec);
	
	
	temp=1;
	while(dec>0) {
		int remanider=dec%8;
		oct+=temp*remanider;
		dec/=8;
		temp*=10;
	}
	System.out.println("Octal number equallent to "+hex+" is "+oct);
	sc.close();
}
}
