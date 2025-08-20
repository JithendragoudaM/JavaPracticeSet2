package PracticeSet2;

//21. Write a program to find number and sum of all integer between 100 and 200 which are divisible by 9


public class _21th_Sumof_Int_DIVby9 {
public static void main(String[] args) {
	int min=100;
	int max=200;
	int sum=0;
	System.out.print("The numbers between 100 and 200 which are divisible by 9 are: ");
	for (int i=min;i<=max; i++) {
		if(i%9==0) {
			System.out.print(i+" ");
			sum=sum+i;
		}
	}
	System.out.println();
	System.out.println("Sum of numbers between 100 and 200 which are divisible by 9 is "+sum);
}
}