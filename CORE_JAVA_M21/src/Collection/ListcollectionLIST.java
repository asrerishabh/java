package Collection;
import java.util.List;
import java.util.ArrayList;

public class ListcollectionLIST {
public static void main(String[] args) {
	List l1 = new ArrayList();
	l1.add("jyoti");
	l1.add("rajni");
	l1.add("ankit");
	l1.add("rudra");
	l1.add("rishabh");
	l1.add(2,"rudranarayan");
	
	List l2 = new ArrayList();
	l2.add("subaham");
	l2.add(0,l1);
	System.out.println("after replaing"+l1);
	// to access an object
	System.out.println(l1.get(4));
	
l1.setBackground(4,"manish");
System.out.println(l1);
}

}