
package PracticeSet2;

import java.util.Scanner;

// 60. Write Java program to Find the (GCD) Greatest Common Divisor
//61. Write Java program to Find the (LCM) Lowest Common Multiple

public class _60thAnd61st_Greatest_Common_Devisor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter two numbers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int d=a;
        int c=b;
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        int lcm=(d*c)/a;
                
        System.out.println("The GCD of " + d + " and " + c + " is " + a);
        System.out.println("LCM = "+lcm);
        sc.close();
    }

}


