package PracticeSet2;

import java.util.Scanner;

//38. Write a program to print fibonacci series upto n terms

public class _38th_Fibonacci_Series {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.print("Enter a number:");
	int n=sc.nextInt();
	System.out.println();
	
	int pre=0;
	int post=1;
	System.out.print(pre+" "+post+" ");
	/*while(sum<= n) {
		
		sum=pre;
		sum=post+sum;
		if(sum<=n){
		System.out.print(sum+" ");
		}
		post=pre;
		pre=sum;
		*/
	for (int i=2; i<n;i++) {
		
		int sum=pre+post;
		System.out.print(sum+" ");
		
		pre=post;
		post=sum;
	}
	sc.close();
}
}
