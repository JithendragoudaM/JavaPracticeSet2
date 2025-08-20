package PracticeSet2;


import java.util.Scanner;

//45. Write a Program to print Prime factors in java

public class _45th_Prime_factors {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter a number: ");
	int num=sc.nextInt();
	System.out.println("The prime factors of "+num+" are: ");
	while(num%2==0) {
		System.out.print(2+" ");
		num/=2;
	}
	for(int i=3; i<=Math.sqrt(num); i+=2) {
		while(num%i==0) {
			System.out.print(i+" ");
			num/=i;
		}
	}
	if(num>2) {
		System.out.println(num);
	}
	sc.close();
		
}
}


