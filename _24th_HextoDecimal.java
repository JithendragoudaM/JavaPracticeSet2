
package PracticeSet2;

import java.util.Scanner;

//24. Write a program to convert Hexadecimal to Decimal number system

public class _24th_HextoDecimal {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter a Hexadecimal number:");
		String  hex=sc.next();
		long decimal=0;
		int temp=1;
		for(int i=hex.length()-1; i>=0; i--) {
			char hexdigit=hex.charAt(i);
			int digit;
			if(hexdigit>='0' && hexdigit<='9') {
				digit=hexdigit-'0';
			}
			else
				digit=hexdigit-'A'+10;
			
			decimal+=digit*temp;
			temp*=16;
		}
		
		
		System.out.println("The decimal equalent value of "+hex+" is "+decimal);
		sc.close();
		}
}
