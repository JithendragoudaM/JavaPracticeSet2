package PracticeSet2;

import java.util.Random;
import java.util.Scanner;

//65. Write Java program to Generate Random Numbers from 0 to given Range

public class _65th_Random_Numbers {
public static void main(String[] args) {
	
	Scanner sc=new Scanner(System.in);
	int n=sc.nextInt();
	Random rand=new Random();
	int random=rand.nextInt(0, n);
	System.out.println(random);
	sc.close();
}
}
