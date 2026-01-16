package Arrays;

import java.util.Arrays;
import java.util.Scanner;

public class prac {
	public static void main(String[] args) {

		int rev=0;
		int no=153;
		int t=no;
		while(t>0)
		{
			int rem=t%10;
			rev=rev*10+rem;
            t=t/10;
		}
	if(rev==no)
	{
		System.out.println("palindrom");
	}
	else {
		System.out.println("not");
	}
	}
	}
	

