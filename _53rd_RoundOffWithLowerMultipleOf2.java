package PracticeSet2;

//53. Write Java program to Round off an integer number to the next lower multiple of 2

import java.util.Scanner;

public class _53rd_RoundOffWithLowerMultipleOf2 {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.print("Enter a number: ");
	int num=sc.nextInt();
	if(num%2==0) {
		System.out.println(num);
	}
	else
		System.out.println(num-1);
	sc.close();
}
}
