package PracticeSet2;

import java.util.Scanner;

//36. Write a program to find 1's complement of a number in java

public class _36th_1s_Complement {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.print("Enter binary number: ");
	String bin=sc.next();
	StringBuilder ones=new StringBuilder();
	
	 for (int i = 0; i < bin.length(); i++) {
         char c = bin.charAt(i);
         if (c != '0' && c != '1') {
             System.out.println("Invalid input. Please enter a valid binary number.");
             sc.close();
             return;
         }
     }
	
	for(int i=0; i<bin.length(); i++){
		if(bin.charAt(i)=='0') {
			ones.append('1');
		}
		else
			ones.append( '0');
	}
	System.out.println("1's Complement number: "+ones);
	sc.close();
	
}
}
