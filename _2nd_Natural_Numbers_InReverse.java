package PracticeSet2;

// 2. Write a program to print all natural numbers in reverse


import java.util.Scanner;

public class _2nd_Natural_Numbers_InReverse {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Give two number From where to what number do you want to print natural numbers?");
	int j=sc.nextInt();
	System.out.println("To");
	int n=sc.nextInt();
	if(j>0) {
	System.out.println("The natural number from "+j+" to "+n+" in reverse are :");
	for (int i=j;i>=j&&n>=j;i++) {
		System.out.print(n);
		System.out.print(" ");
		n-=1;
	}
	}
	sc.close();
	}
	
}
