package Practice;
import java.util.Scanner;
public class PrimeNumber {
	public static void main(String[] args) {
		
	Scanner s = new Scanner(System.in);
	System.out.println("enter a number");
	int n = s.nextInt();
	if(isPrime(n)) 
	{
		System.out.println(n + "prime no");
	}
	else 
	{
		System.out.println(n+ " not prime");
	}
	

	static boolean(isPrime(int n1))
	{
		if(n1<=1)
			return false;
		for(int i=2;i<=Math.sqrt(n1);i++)
		{
			if(n1%i==0)
				return false;
		}
		return true;
	}


