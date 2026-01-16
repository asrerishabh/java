package abstraction;

public class DriverShape {
	
	public static void main(String[] args) {
		
		Shape s = new Square(5);
		System.out.println(s.area());
		System.out.println(s.premeter());
		
		Shape s1= new Rectangle(5,5);
		System.out.println(s1.area());
		System.out.println(s1.premeter());
	}
}


