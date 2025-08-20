package PracticeSet2;

import java.util.Scanner;

//17. write a program to Check Whether a Given Number is Prime or Not

public class _17th_Prime_Number {
public static void main(String[] args) {
	try (Scanner sc = new Scanner(System.in)) {
		System.out.print("Enter a number: ");
		int num=sc.nextInt();
		if(num<=1){
			System.out.println(num+" is not a prime number");
			return;
		}
		else if(num>1) {	
			int n=(int)Math.sqrt(num);
			for(int i=2; i<=n; i++) {
				if(num%i==0) {
					System.out.println(num+" is not a prime number");
					return;  
				}
				
			}
			System.out.println(num+" is a prime number");
			
			}
		else
			System.out.println(num+" is not a prime number");
		sc.close();
	
	}
}
}	


