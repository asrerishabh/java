package Practice;
import java.util.Scanner;
// swap number without using third variable
public class SwapNumber {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter first number: ");
		int a=sc.nextInt();
		
		System.out.println("enter second number");
		int b= sc.nextInt();
		
	int t= a;
	a=b;
	b=t;
	
	System.out.println(a);
	System.out.println(b);
	
	}
	

}
