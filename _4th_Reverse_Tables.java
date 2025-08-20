package PracticeSet2;

import java.util.Scanner;

//4. Write a program to print reverse tables

public class _4th_Reverse_Tables {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Which number tables do you want: ");
		int num=sc.nextInt();
		for(int i=10; i>=1; i--) {
			System.out.println(num+"X"+i+"="+i*num);
		}
		sc.close();
	}
}
