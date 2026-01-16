package string;

public class Total_characterInString_prac {

	public static void main(String[] args) {
		String s= "hello java";
		int count =0;
		
		for(int i= 0;i<s.length();i++)
		{
			if(s.charAt(i)!=' ')
			{
				count++;
			}
		}
		System.out.println("no of character : " + count);
		
		
		
	}
}
