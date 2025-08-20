package PracticeSet2;

//43. Write a Program to print All Armstrong numbers between 1 to 1000

public class _43rd_Armstrong_number_1to1000 {
public static void main(String[] args) {
	int stop=1000;
	int sum=0;
	for(int i=1; i<stop; i++) {
		int j=i;
		int numDigits = String.valueOf(j).length();
		while(j>0) {
			int rem=j%10;
			sum+=Math.pow(rem, numDigits);
			j/=10;
		}
		if(sum==i) {
			System.out.print(i+" ");
		}
		sum=0;
	}
/*	int num=25; // For reference only
	System.out.println();
	System.out.println(String.valueOf(num));
	System.out.println(String.valueOf(num).length());   */
}
}
