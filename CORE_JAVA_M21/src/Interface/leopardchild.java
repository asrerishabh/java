package Interface;

public class leopardchild implements Cat,Tiger
{
	@Override
	public void watchF()
	{
		System.out.println("watching");
		
	}
@Override
public void hunt()
{
	System.out.println("carefully watching");
}

@Override
public void run()
{
	System.out.println("running");
}
}
