package stringbuffer;
// W A J P to to reverse a string without using reverse method.
public class Reverse {
public static void main(String[] args) {
	StringBuilder s = new StringBuilder ("core");
	for(int i = 0;i< s.length()/2;i++)
	{
		char first = s.charAt(i);
		char last = s.charAt((s.length()-1-i));
		s.setCharAt(i, last);
		s.setCharAt(s.length()-1-i, first);
			
	}
	System.out.println(s);


	
}
}
