// 1. Write a program to print all natural numbers from 1 to n

package PracticeSet2;

import java.util.Scanner;

public class _1st_Natural_Numbers {
public static void main(String[] args) {
	Scanner sc= new Scanner(System.in);
	System.out.println("Until what number do you want to print natural numbers? ");
	int n=sc.nextInt();
	System.out.println("The natural numbers until "+n+" are: ");
	for (int i=1; i<=n; i++) {
		System.out.print(i);
		System.out.print(" ");
	}
	sc.close();
}
}
