package Collection;
import java.util.List;
import java.util.ListIterator;
import java.util.ArrayList;

public class previousList {
public static void main(String[] args) {
	
	List l = new ArrayList();
	l.add("apple");
	l.add("banana");
	l.add("orange");
	l.add("papaya");

	ListIterator li1 =l.listIterator(l.size());// access in reverse direction
	while(li1.hasPrevious()) {
		System.out.println(li1.previous());
		
		// to access element using get(int) method
		for(int i = 0;i<l.size();i++)
		{
			System.out.println(l.get(i)); 
	
		}
		
	};
}
}
