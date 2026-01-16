package Exception;
import java.util.Scanner;
public class NegativeQuantityException {
	public static void main(String[] args) throws NegativePriceException
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("enter quantity");
		int price= sc.nextInt();
		if(price<0)
		{
			throw new NegativePriceException();
		}
		else
		{
			System.out.println("accepted");
		}
	}

	

}
