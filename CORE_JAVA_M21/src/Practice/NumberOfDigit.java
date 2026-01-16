package Practice;
import java.util.Scanner;

public class NumberOfDigit {
	public static void main(String[] args) {
		int no1 =0,a=0;
		Scanner s = new Scanner(System.in);
		System.out.println("enter any number : ");
		int no = s.nextInt();
		if(no<0)
		{
			no= no*-1;
			
		}
		else if (no==0)
		{
			no=1;
		}
		while(no>0)
		{
			no = no/10;
			a++;
		}
		System.out.println("number of digit in given number: "+a);
	}

}
