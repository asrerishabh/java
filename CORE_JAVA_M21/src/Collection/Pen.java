package Collection;

public class Pen implements Comparable<Pen>{
	@Override 
	public int compareTo(Pen p)
	{
		return (this.cost-p.cost);
	}
	int cost;
	Pen (int cost)
	{
		this.cost=cost;
	}
	@Override
	public String toString()
	{
		return"pen[cost ="+cost+""];
		
		
	}
	

	
}
