package PracticeSet2;

import java.util.Scanner;

//23. Write a program to check whether a number is a Strong Number or not

public class _23rd_Strong_Number {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.print("Which number Factorial do you need ?");
	System.out.println();
	
	int f=sc.nextInt();
	int OriginalF=f;
	int prod=1;
	int sum=0;
	int k=0;
	while(f>0) {
				k=f%10;
	
		for(int j=1; j<=k;j++) {
		
			prod*=j;
		}
		sum=sum+prod;
		prod=1;
		f=f/10;
	}
	System.out.println("Sum of each digits factorial = "+sum);
	
	if(OriginalF==sum)
		System.out.println(OriginalF+" is a Strong Number");
	else
		System.out.println(OriginalF+" is not a Strong Number");
	sc.close();
}
}