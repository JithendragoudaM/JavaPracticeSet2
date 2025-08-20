package PracticeSet2;

//6. Write a program to print reverse alphabets from Z to A

public class _6th_Alphabets_In_Reverse {
	public static void main(String[] args) {
		System.out.print("Upper case Alphabets in revers: ");
		for(char ch='Z'; ch>='A'; ch--) {
			System.out.print(ch+" ");
		}
		System.out.println();System.out.println();
		System.out.print("Lower case Alphabets in reverse: ");
		for(char ch1='z'; ch1>='a'; ch1--) {
			System.out.print(ch1+" ");
		}
	}
}
