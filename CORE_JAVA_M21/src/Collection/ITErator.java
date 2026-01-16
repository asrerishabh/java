package Collection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public class ITErator {
public static void main(String[] args) {
	Collection c = new ArrayList();
	c.add(70);
	c.add(80);
	c.add(90);
	Iterator i =c.iterator();
	while(i.hasNext())
	{
		System.out.println(i.next());
	}
}
}
