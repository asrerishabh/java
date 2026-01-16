package Practice;
import java.util.Scanner;
public class Factorial {
	public static void main(String[] args)
	{
		int factorial = 1;
		Scanner s = new Scanner(System.in);
		System.out.println("enter a number");
	//int	number =s.nextInt();
		int number = 6;
		for(int i =1;i<=number;i++)
		{
			factorial= factorial*(i);
		}
		System.out.println("factorial no is "+factorial);
	}

	

}
