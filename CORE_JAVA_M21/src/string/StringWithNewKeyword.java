package string;



	public class StringWithNewKeyword {

		public static void main(String[] args) {
			
			String s = new String("Java");
			String s1 = "Java";
			
			System.out.println(s==s1);// false because object is different
			System.out.println(s.equals(s1));// true because it compares value i.e java equals java
			
			System.out.println(s.hashCode());
			System.out.println(s1.hashCode());

		}

	}

