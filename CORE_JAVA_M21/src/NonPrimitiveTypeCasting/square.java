package NonPrimitiveTypeCasting;

public class square extends shape {
	int side;
	square(int side)
	{
		this.side=side;
	}
 @Override
 public double area()
 {
	 return side*side;
 }
 @Override
 public double perimeter()
 {
	 return 4*side;
 }
}
