package PracticeSet2;

import java.util.Scanner;

//20. Write a program to enter the numbers till the user wants and at the end the program should display the largest and smallest numbers entered

public class _20th_Largest_and_Smallest {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	char ch;
	double start;
	double temp=0;
	double next=0;
	double big=0;
	double small=0;
	
	do {
		System.out.println("Enter the number");
		double num = sc.nextDouble();
		start=num;
		if(temp>=start && next>=start) {
			if(temp>next) {
				big=next;
				small=start;
			}
			else {
				big=temp;
			small=start;}			
		}
		else if(temp<=start && next<=start){
			if(temp<next) {
				small=temp;
				big=start;
			}
			else {
				small=next;
				big=start;
			}
			
		}
		temp=start;
		next=temp;
		
		
		System.out.println();
		System.out.print("Do you want to give another number(y/n?: ");
		ch=sc.next().charAt(0);
	}while(ch=='y'||ch=='Y');
	
	System.out.println();
	System.out.println("Biggest number in given numbers is "+big);
	System.out.println("Smallest number in given number is "+small);
	
	sc.close();
	
}
}
