package PracticeSet2;

import java.util.Scanner;

//62. Write Java program to Extract words from a given sentence

public class _62nd_Extracting_Words {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter a sentence: ");
	String str=sc.nextLine();
	for(char c=str.charAt(0); c<str.length()-1; c++) {
		System.out.print(c);
		if(c==' ') {
			System.out.println();
		}
		
	}
	sc.close();
	
}
}
