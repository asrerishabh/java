//	WJP to reverse a given string
package string;

public class ReverseAString {
// approach 1-->
	public static void main(String[] args) {
	/*	String s = "banana";
			String	rev = "";
				
		for(int i=s.length()-1; i>=0; i--) {  // here length mehtod count no of character i.e. 7 but charAt follow index so it will count 6. 
			                                    //i.e (s.length-1);
			rev = rev+s.charAt(i);	
		}
		System.out.println(rev); */
		
		
// second approach 2-- by converting string to char array type
		
	/*	String s = "banana";
		String rev = "";
		char a[]=s.toCharArray();
		for(int i = a.length-1;i>=0;i--)
		{
			rev = rev+a[i];
			
		}
		System.out.println(rev);  */
		
		
/*	//	Approach 3 using stringBuffer --- it has method reverse() that directly reverse A STRING---reverse method only present in string buffer and string builder.
		StringBuffer s = new StringBuffer("welcome");
		System.out.println(s.reverse());
		*/
		
		String s= " banana";
		String rev = "";
		
		for(int i =s.length()-1;i>=0;i--)
		{
			rev = rev+s.charAt(i);
		}
		System.out.println(rev);
	}
}

