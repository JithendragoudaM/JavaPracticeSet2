package PracticeSet2;

import java.util.Scanner;

public class _48th_Factors_of_Negative_Integer {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.print("Enter a number: ");
	int num=sc.nextInt();
	for(int i=1;  i<=Math.abs(num); i++) {
		if(num%i==0) {
			System.out.print(i+" "+(-i)+" ");
		}
	}
	sc.close();

}
}
