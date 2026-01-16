package Practice;
import java.util.Scanner;
// ques -- 153-->1*3+ 5*3 + 3*3
public class ArmstrongNumber {
	public static void main(String[] args) {
		int arm =0,a,no;
		Scanner sc = new Scanner(System.in);
		System.out.println("enter any number : ");
		no = sc.nextInt();
		int temp=no;
		while(no>0)
		{
			a= no%10;
			no=no/10;
			arm = arm+a*a*a;
		}
		if (arm==temp)
		{
			System.out.println("armstrong number");
		}
		else {
			System.out.println("not armstrong number");
			
		}
	}

}
