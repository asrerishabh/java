package Collection;

public class Book {
	int id;
	String bookname;
	int price;

	Book(int id ,String bookname,int price)
	{
		this.id=id;
		this.bookname =bookname;
		this.price=price;
	}
	@Override
	public String toString()
	{
	return "id: "+id+"  price:  "+price+" bookname :"+bookname;
	}

	@Override 
	public boolean equals(Object o)
	{
		Book n = (Book )o;
		return this.id== n.id;
	}
}
