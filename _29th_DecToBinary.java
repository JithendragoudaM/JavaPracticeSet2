package PracticeSet2;

import java.util.Scanner;

//29. Write a program to convert Decimal to Binary number system

public class _29th_DecToBinary {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.print("Enter a decimal numbe: ");
	int dec=sc.nextInt();
	int origin=dec;
	int bin=0;
	int temp=1;
	while(dec>0) {
		int rem=dec%2;
		bin+=temp*rem;
		dec/=2;
		temp*=10;
	}
	System.out.println("Binary equivalent value to decimal number "+origin+" is "+bin);
	sc.close();
}
}
