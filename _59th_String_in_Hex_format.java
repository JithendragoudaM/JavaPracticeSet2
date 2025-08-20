package PracticeSet2;

import java.util.Scanner;

//59. Write Java program to Print string in hexadecimal format

public class _59th_String_in_Hex_format {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.print("Enter a string: ");
	String str=sc.next();
	StringBuilder Hex=new StringBuilder();
	for(char ch:str.toCharArray()) {
		Hex.append(String.format("%02X",(int) ch));
	}
	
		
	System.out.println("Hexa decimal of this string is: "+Hex.toString().trim());
	sc.close();
	
}
}
