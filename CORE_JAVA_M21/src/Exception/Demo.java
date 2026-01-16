package Exception;

public class Demo {
public static void main(String[] args) {
	try {
		int[]n = {2,3,4,};
		System.out.println(n[3]);
	}
	catch(ArithmeticException) {
		
	}
	finally {
		System.out.println("terminated");
	}
}
}
