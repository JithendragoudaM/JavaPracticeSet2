package PracticeSet2;

//7. Write a program to print all Odd numbers between 1 to 100

public class _8th_Odd_1to100 {
public static void main(String[] args) {
	int i=1;
	int n=100;
	int count=0;
	System.out.print("Odd numbers between 1 to 100: ");
	do {
		if(i%2!=0) {
			System.out.print(i+" ");
			count++;
		}
		i++;
		
	}while(i<=n);
	System.out.println();
	System.out.println("Total Odd numbers are: "+count);
}
}
