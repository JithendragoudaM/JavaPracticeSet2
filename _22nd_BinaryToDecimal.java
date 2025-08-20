package PracticeSet2;

import java.util.Scanner;

//22. Write a program to convert a binary number into a decimal number without using array, function and while loop

public class _22nd_BinaryToDecimal {
public static void main(String[] args) {
	@SuppressWarnings("resource")
	Scanner sc=new Scanner(System.in);
	System.out.print("Enter a binary number:");
	long  bin=sc.nextLong();
	long origin=bin;
//	long dub=bin;
//	long count=0;
//	long prod=1;
	long sum=0;
// long temp=0;
	int pos=0;
	

	/*while(dub>0) {
		temp=dub%10;
		count++;
		dub=dub/10;
	}
	//System.out.println(count);
	temp=0;
	
	for(int i=0; i<count; i++) {
		temp=bin%10;
		if(temp>1) {
			System.out.println("You have not entered the binary number, please retry");
			break;}
		else {
		prod=temp*(int)Math.pow(2,i);
		sum=sum+prod;
		bin=bin/10;}*/
		
	while(bin>0) {
		long lastdigit=bin%10;
		if(lastdigit>1) {
			System.out.println("You have not entered a binary number, plesae retry");
			return;
		}
		sum+=lastdigit*Math.pow(2, pos);
		bin/=10;
		pos++;
	}
	
	System.out.println("The decimal equalent value of "+origin+" is "+sum);
	sc.close();
	}
	
}

