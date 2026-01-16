package Exception;

public class NegativePriceException extends Exception

{
	@Override
	public String getMessage()
	{
		return"not allowed";
	}
}
