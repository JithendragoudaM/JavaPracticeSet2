package PracticeSet2;

//Write a program to print all even numbers between 1 to 100

public class _7th_Even_1to100 {
public static void main(String[] args) {
	System.out.print("Even numbers from 1 to 100: ");
	int n=100;
	int i=1;
	int count=0;
	do {
		if(i%2==0)
		{
			System.out.print(i+" ");
			count++;
		}
		i++;
	}while(i<=n);
	System.out.println();
	System.out.println("Total Even numbers are: "+count);
}
}
