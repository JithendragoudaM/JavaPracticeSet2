package PracticeSet2;

import java.util.Scanner;

//3. Write a program to print tables

public class _3rd_Tables {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Which number tables do you want: ");
	int num=sc.nextInt();
	for(int i=1; i<=10; i++) {
		System.out.println(num+"X"+i+"="+i*num);
	}
	sc.close();
}
}
