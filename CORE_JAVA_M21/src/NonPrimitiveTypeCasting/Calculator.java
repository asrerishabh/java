package NonPrimitiveTypeCasting;

public class Calculator extends Cal{
	@Override
	public void pow(int m ,int n)
	{
		int power =1 ;
		for(int i =1; i<=n ;i++)
		{ 
			power =power*m;
		}
		System.out.println(power);
	}
}
