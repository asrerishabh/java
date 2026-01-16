package Collection;

import java.util.ArrayList;
import java.util.List;
import java.util.Vector;

public class Bookdriver {
	public static void main(String[] args) {
		

		 Book b1 = new Book(101,"abc",200);
		 Book b2 =new Book (102,"abcd",900);
		 Book b3 =new Book (102,"abcde",2800);
		
		 
		 List a = new ArrayList();
		 a.add(b1);
		 a.add(b2);
		 a.add(b3);
		 System.out.println(a);
		 Vector<Book> v = new Vector<>();
		 for(Book b:a)
		 {
			 if(!(v.contains(b)))
			 {
				 v.add(b);
			 }
		 }
	System.out.println("after storing new unique book");
	for(Book b: v)
	{
		System.out.println(b);
	}
	}
}
