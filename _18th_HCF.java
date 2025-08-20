package PracticeSet2;

import java.util.Scanner;

//18. Write a program to calculate HCF of Two given number

public class _18th_HCF {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter two number:");
	int num=sc.nextInt();
	int num2=sc.nextInt();
	int hcf=1;
	for (int i=1;i<num||i<num2; i++) {
		if(num%i==0 && num2%i==0) {
			 hcf=i;
			
		}
	}
	System.out.println("HCF of "+num+" and "+num2+" is "+hcf);
	sc.close();
}
}
