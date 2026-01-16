package methods;

public class restaurant 
{
	int price;
	String brand;
	
	restaurant (String brand, int price )
	{
	this.brand = brand;
	this.price =price;
	}
	public static void main (String [] args)
	{
restaurant p = new restaurant ("rey", 30);
}
}
