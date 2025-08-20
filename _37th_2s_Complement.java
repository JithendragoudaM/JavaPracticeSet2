package PracticeSet2;

import java.util.Scanner;

public class _37th_2s_Complement {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.print("Enter binary number: ");
	String bin=sc.next();
	StringBuilder ones=new StringBuilder();
	
	 for (int i = 0; i < bin.length(); i++) {
         char c = bin.charAt(i);
         if (c != '0' && c != '1') {
             System.out.println("Invalid input. Please enter a valid binary number.");
             sc.close();
             return;
         }
     }
	
	for(int i=0; i<bin.length(); i++){
		if(bin.charAt(i)=='0') {
			ones.append('1');
		}
		else
			ones.append( '0');
	}
	  StringBuilder twos = new StringBuilder(ones.toString());
      boolean carry = true;
      
      for (int i = ones.length() - 1; i >= 0; i--) {
          if (carry) {
              if (twos.charAt(i) == '1') {
                  twos.setCharAt(i, '0');  // If it's 1, set to 0 and carry remains
              } else {
                  twos.setCharAt(i, '1');  // If it's 0, set to 1 and stop the carry
                  carry = false;
              }
          } else {
              break;  // No carry, no need to continue
          }
      }

      // If carry is still true, it means we need to add an extra 1 at the start
      if (carry) {
          twos.insert(0, '1');
      }

      System.out.println("2's Complement: " + twos);
      sc.close();
}
}
