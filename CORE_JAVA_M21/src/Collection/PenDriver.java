package Collection;

import java.util.SortedSet;
import java.util.TreeSet;

public class PenDriver {
public static void main(String[] args) {
	Pen p1= new Pen(10);
	Pen p2= new Pen(20);
	Pen p3= new Pen(30);
	SortedSet<Pen> s = new TreeSet<>();
	s.add(p1);
	s.add(p2);
	s.add(p3);
	System.out.println(s);
}
}
