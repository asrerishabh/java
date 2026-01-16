package Collection;

public class student {
int id;
String name ;
public student(int id,String name)
{
	super();
	this.id = id;
	this.name = name;
}
@Override
public String toString()
{
	return "ID: "+id+"  NAME:  "+name; 
}
}
