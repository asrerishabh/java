package Exception;

public class MessagewhyException {
	public static void main(String[] args) {
		try {
			System.out.println("calculation start");
			String s = null;
			System.out.println(s.length());
			
		}
		catch(NullPointerException e)
		{
			//System.out.println(e.getMessage());
			e.printStackTrace();
		}
	}

}
