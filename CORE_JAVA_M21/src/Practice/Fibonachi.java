package Practice;

import java.util.Scanner;

//fibonacchi meaning where sum of first two number is equal to next number.0,1,1,2,3,5,8....
public class Fibonachi {
	public static void main(String[] args)
	{
		Scanner s = new Scanner(System.in);
		System.out.println("enter number of terms");
		int number = 8;
		int first =0 , second =1 , next;
		System.out.println("fibonacchi series is");
		for(int i =0;i<=number;i++)
		{
			System.out.println(first  + "");
			next = second+first;
			first=second;
			second=next;
		}
		
	}

}
