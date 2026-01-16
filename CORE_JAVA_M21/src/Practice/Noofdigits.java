package Practice;

import java.util.Scanner;

public class Noofdigits {
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.println("enter a number  ");
	int str = sc.nextInt();
	int a =0;
	int s1 =0;
	if(s1<0) {
		s1= s1*-1;
	}
	else if (s1==0) {
		s1=1;
	}
	while(s1>0) {
		s1= s1/10;
		a++;
	}
	System.out.println(" noof digit :"  +a);
	
}
}
