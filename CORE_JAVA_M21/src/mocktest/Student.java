package mocktest;

public class Student {
	 public class student {
		 String name;
		 int roll;
		 
		 student(String name,int roll)
		 {
		  this.name = name;
		  this.roll = roll;
		 }

		   public void details() {
		  
		 }
		 
		 public void marks(int a) {
		  if (a > 90) {
		   System.out.println("A+");
		  }
		  
		  else if ( a <= 90 && a >= 70) {
		   System.out.println("B+");
		  } else if ( a <= 70 && a >= 50 ) {
		   System.out.println("C+");
		  } else if (a< 50) {
		   System.out.println("Fail");
		  }
		 }
		 
		 public static void main(String[] args) {
		  student s = new student("Fahad", 23);
		  s.name = "Fahad";
		  s.marks(55);
		  
		  student s1 = new student("Alex" , 12);
		  s1.marks(67);
		  
		  student s2 = new student("Sam" , 34);
		  s2.marks(87);
		 }
		 
		 
}
