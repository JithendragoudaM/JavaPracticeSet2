package PracticeSet2;

import java.util.Scanner;

//32. Write a program to convert Binary to Hexadecimal number system

public class _32nd_BinToHex {
public static void main(String[] args) {
	@SuppressWarnings("resource")
	Scanner sc=new Scanner(System.in);
	System.out.print("Enter binary number: ");
	int bin=sc.nextInt();
	int origin=bin;
	int dec=0;
	int pos=0;
	while(bin>0) {
		int rem=bin%10;
		if(rem>1) {
			System.out.println("You have not entered the binary number, please retry");
			return;
		}
		dec+=rem*Math.pow(2, pos);
		bin/=10;
		pos++;
	}
	int oct=0;
	int temp=1;
	while(dec>0) {
		int rem=dec%8;
		oct+=temp*rem;
		dec/=8;
		temp*=10;
	}
	System.out.println("Octal equivalent value to binary number "+origin+" is "+oct);
	sc.close();
}
}
