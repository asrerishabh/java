package Exception;

import java.util.Scanner;

public class userException {

	public static void main(String[] args) throws LateException {
		
		Scanner sc= new Scanner(System.in);
		System.out.println("enter time");
		double time= sc.nextDouble();
		
		if(time>11)
		{
			throw new LateException();
		}
		else {
			System.out.println("welcome to class");
		}
	}

	public String getMessage() {
		// TODO Auto-generated method stub
		return null;
	}
}
