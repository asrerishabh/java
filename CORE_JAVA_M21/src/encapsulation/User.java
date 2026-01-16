package encapsulation;

 class Reataurant 
 {
	private String food = "dal.roti";
	public String getFood()
	{
		return food;
	}
}
class  User
{
	public static void main(String[] args) 
	{
		Reataurant r = new Reataurant();
		System.out.println(r.getFood());
		
	}
}
