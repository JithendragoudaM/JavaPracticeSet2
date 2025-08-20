package PracticeSet2;

import java.util.Scanner;

//50. Write a Program to Check Given String is a Palindrome or Not

public class _50th_String_polifrome {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter a word:");
	String str=sc.next();
	
	StringBuilder Rev=new StringBuilder();
	for(int c=str.length()-1; c>=0;c--) {
		Rev.append(str.charAt(c));
	}
	System.out.println(Rev);
	
	if(str.equals(Rev.toString())) {
		System.out.println(str+" is polindrome");
	}
	else
		System.out.println(str+" is not polindrome");
	sc.close();
}
}
