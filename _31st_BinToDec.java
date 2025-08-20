package PracticeSet2;

import java.util.Scanner;

//31. Write a program to convert Binary to Decimal number system

public class _31st_BinToDec {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.print("Enter binary number: ");
	int bin=sc.nextInt();
	int origin=bin;
	int dec=0;
	int pos=0;
	while(bin>0) {
		int rem=bin%10;
		dec+=rem*Math.pow(2, pos);
		bin/=10;
		pos++;
	}
	System.out.println("Decimal number equivalent binary number "+origin+" is "+dec);
	sc.close();
}
}
