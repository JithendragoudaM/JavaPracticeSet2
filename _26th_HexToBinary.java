package PracticeSet2;

import java.util.Scanner;

//26. Write a program to convert Hexadecimal to Binary number system


public class _26th_HexToBinary {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter Hexa Decimal number:");
	String hex=sc.next();
	int temp=1;
	int dec=0;
	for(int i=hex.length()-1; i>=0; i--) {
		char hexdigit=hex.charAt(i);
		int digit;
		if(hexdigit>='0' && hexdigit<='9') {
			digit=hexdigit-'0';
		}
		else {
			digit=hexdigit-'A'+10;
		}
		
		dec+=digit*temp;
		temp*=16;
	}
	System.out.println(dec);
	String bin="";
	while(dec>0) {
		int remainder=dec%2;
		bin=remainder+bin;
		dec/=2;
	}
	System.out.println("Binary equavalent of hexadecimal number "+hex+" is "+bin);
	sc.close();
	
	//String addition reference
	/*String st="101";
	int n=2;
	String s=st+n;
	String S2=n+st;
	System.out.println(s);
	System.out.println(S2);*/
}
}
