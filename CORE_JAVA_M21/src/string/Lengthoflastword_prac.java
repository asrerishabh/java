package string;

public class Lengthoflastword_prac {

	  public static void main(String[] args) {
	        String s = "fly to the moonpoll ";
	        System.out.println(lengthOfLastWord(s));
	    }

	    public static int lengthOfLastWord(String s) {
	        String str = s.trim();         // Remove leading/trailing spaces
	        int count = 0;
	        
	        
	        for (int i = str.length() - 1; i >= 0; i--) 
	        {   // Start from end
	            if (str.charAt(i) != ' ') 
	            {                           // Compare with char ' '
	                count++;
	            } else
	            {
	                break;
	            }
	        }
	        return count;        // Add return statement
	    }
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	/*
	public static void main(String[] args) {
		String s= "fly to the moon ";
		System.out.println(Lengthoflastword(s));
	}
	
	public static int Lengthoflastword(String s)
	{
		String Str = s.trim();
		int count = 0;
		for(int i = Str.length()-1;i>=0;i--)
		{
			if(Str.charAt(i)!='')
			{
				count++;
			}
			else
			{
				break;
			}
		}
		return count;
	}
}
*/