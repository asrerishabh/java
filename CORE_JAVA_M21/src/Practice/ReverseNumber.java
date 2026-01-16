package Practice;

import java.util.Scanner;

public class ReverseNumber {
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		
		System.out.println("enter number : ");
		int no = s.nextInt();
		int   rev=0,remainder;
		//int t= no;
		while(no>0)
		{
			remainder=no%10;
			rev = rev*10+remainder;
			no = no/10;
		}
		System.out.println("reverse :"+rev);
	}

}
