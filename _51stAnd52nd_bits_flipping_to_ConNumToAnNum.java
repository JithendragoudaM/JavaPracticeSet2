package PracticeSet2;

import java.util.Scanner;

//51. Write Java program to print bits that need to be flip to convert a number to another number
//52. Write Java program to Count the number of bits to be flipped to convert a number to another number

public class _51stAnd52nd_bits_flipping_to_ConNumToAnNum {
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.print("Enter two numbers:");
	int a=sc.nextInt();
	int b=sc.nextInt();
	int c=a^b;
	int count=0;
	System.out.print("Bits to flip to convert " + a + " into " + b + " are at positions: ");
	/*StringBuilder bin=new StringBuilder();
	
	while(c>0) {
		int rem=c%2;
		bin.append(rem);
		c/=2;
	}
	for(int i=0; i<bin.length(); i++) {
		if(bin.charAt((i))=='1') {
			System.out.print(i+" ");
			count++;
			 
		}
	}*/
	
	int pos=0;
	while(c>0) {
		if((c&1)==1) {
			System.out.print(pos+" ");
			count++;
		}
		c>>=1;
		pos++;
		
	}
	System.out.println();
	System.out.println("The number of bits that need to be flipped to convert " + a + " into " + b + " is: " + count);

	sc.close();
}
}
