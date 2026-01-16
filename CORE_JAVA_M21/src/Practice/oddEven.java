package Practice;
import java.util.Scanner;

public class oddEven {
	public static void main(String[] args) {
		int n;
		System.out.println("enter any  number");
		Scanner r = new Scanner(System.in)	;
		int n1 = r.nextInt();
		if(n1 % 2 == 0)
		{
			System.out.println("even");
			
		}
		else
		{
			System.out.println("odd num");
		}
	}

}
