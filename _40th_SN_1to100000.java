package PracticeSet2;

// Program to print all Strong numbers between 1 and 100,000

public class _40th_SN_1to100000 {
    public static void main(String[] args) {
        int start = 1;
        int stop = 100000;
        int fact;
        int sum;
        int ed;

        System.out.println("The Strong numbers between " + start + " and " + stop + " are:");
        while(start<=stop) {
        	int temp=start;
        	sum=0;
        	while(temp>0) {
        		fact=1;
        		ed=temp%10;
        		for (int i=1; i<=ed;i++) {
        			fact*=i;
        		}
        	sum=fact+sum;
        	
        	temp=temp/10;
        
        	
        	}
        	if(sum==start)
        		System.out.println(start+" is a strong number");
        	start++;
        }
        
    }
}
