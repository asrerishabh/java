package Practice;

import java.util.Arrays;
import java.util.Scanner;

public class prac {

	public static void main(String[] args) {

int n=151;
int rev=0;
int t=n;
while(t>0)
{
	int rem=t%10;
	rev=rev*10+rem;
	t=t/10;
}
if(rev==n)
{
	System.out.println("num palindrom");
}
else {
	System.out.println("nit");
}

}
	}
