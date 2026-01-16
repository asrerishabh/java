package string;

public class StringConstantPoolArea {
 

		public static void main(String[] args) {
			
			String s = "hello";
			String s1 = "hello";
			
			System.out.println(s==s1);// compare object (object means -- string s = new string("hello");
			                                       //(OBJECT               string s1 = new string("hello");  here object are different so( == false)
			System.out.println(s.hashCode());	
			System.out.println(s1.hashCode());
		}

	}

