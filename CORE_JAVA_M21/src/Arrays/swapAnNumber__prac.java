package Arrays;

import java.util.Scanner;

public class swapAnNumber__prac {
public static void main(String[] args) {
//	int a = 89,b=45;
	int a,b;
	Scanner sc= new Scanner(System.in);
	System.out.println(" enter the first number : " );
	a=sc.nextInt(); 
	
	System.out.println(" \nenter second number : ");
	b= sc.nextInt(); 
	int t= a;
	a= b;
	b=t;
	System.out.println(" first no = " +a);
	System.out.println(" second no = " +b);
	
}
	
	
	
}

