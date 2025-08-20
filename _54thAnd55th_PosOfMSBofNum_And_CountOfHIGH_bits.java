package PracticeSet2;

import java.util.Scanner;

//54. Write Java program to Find the position of MSB bit of an integer number
//55. Write Java program to Count the total HIGH bits in the given number

public class _54thAnd55th_PosOfMSBofNum_And_CountOfHIGH_bits {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter a number: ");
		int num=sc.nextInt();
		int count=0;
		int Hbits=0;
		StringBuilder bin=new StringBuilder();
		
		while (num>0) {
			int rem=num%2;
			
			if(rem==1) {
				Hbits++;
			}
			 bin.insert(0,  rem);
			 num/=2;
			 count++;
		}
		System.out.println(bin);
		System.out.println("MSB position is "+(count-1));
		System.out.println("Count of HIGH bits is:"+Hbits);
		sc.close();
	}
}
