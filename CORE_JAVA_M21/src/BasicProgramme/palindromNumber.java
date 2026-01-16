package BasicProgramme;

import java.util.Scanner;

public class palindromNumber {
	public static void main(String[] args) {
		System.out.println(" enter a number : ");
		Scanner sc = new Scanner(System.in);
		int number = sc.nextInt();
		int reverseNumber = 0, temp = number;
		while (temp > 0) {
			int remainder = temp % 10;// ---it give last number
			reverseNumber = reverseNumber * 10 + remainder;// inn this calculatiom it give last number
			// which placed in first place.
			temp = temp / 10;// -- it give first number
		}
		if (number == reverseNumber)
			System.out.println(" NUMBER IS PALINDROM");
		else
			System.out.println("NUMBER IS not PALINDROM");

	}
}
