package Collection;

import java.util.ArrayList;
import java.util.Collection;

public class FOREacHloop {
	public static void main(String[] args) {
		
	
	Collection c = new ArrayList();
	c.add("pen");
	c.add("marker");
	c.add(100);
	c.add("student");
	c.add(null);
	for(Object o : c)
	{
		System.out.println(o);
	}
}
}
