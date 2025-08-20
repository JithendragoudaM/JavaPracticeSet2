package PracticeSet2;

//41. Write a Program to print All perfect numbers 1 to 10000

public class _41st_Perfect_numbers_1to10000 {
public static void main(String[] args) {
	
	int stop=10000;
	int sum=0;
	System.out.println("Perfect numbers between 1 to "+stop);
	for(int i=1; i<stop; i++) {
		for(int j=1; j<=i/2; j++) {  // i/2:- since a number can be divided only until it's half of the number
			if(i%j==0) {
				sum+=j;
			}
		}
		if(sum==i) {
			System.out.println(i);
		}
		sum=0;
	}
	
}
}
