package PracticeSet2;

import java.util.Scanner;

//30. Write a Program to convert Binary to Octal number system

public class _30th_BinaryToOctal {
public static void main(String[] args) {
	@SuppressWarnings("resource")
	Scanner sc = new Scanner(System.in);
		System.out.print("Enter binary number: ");
		int bin=sc.nextInt();
		int origin=bin;
		int dec=0;
		int oct=0;
		int pos=0;
		while (bin>0) {
			int rem=bin%10;
			if(rem>1) {
				System.out.println("You have not entered the binary number, please retry");
				return;
			}
			dec+=rem*Math.pow(2, pos);
			bin/=10;
			pos++;
		}
		int temp=1;
		while(dec>0) {
			int rem=dec%8;
			oct+=temp*rem;
			temp*=10;
			dec/=8;
			
		}
		
		System.out.println("Ocatal equivalent value to "+origin+" is "+oct);
		sc.close();
	}
}

