package Collection;

import java.util.ArrayList;
import java.util.List;

public class LAPTOPCLASSSSS {
	public static void main(String[] args) {
		

		 Laptop l1 = new Laptop(100,"hp",200);
		 Laptop l2 =new Laptop (1000,"bp",900);
		 Laptop l3 =new Laptop (10099,"cp",2800);
		
		 
		 List a = new ArrayList();
		 a.add(l1);
		 a.add(l2);
		 a.add(l3);
		 
		 for(Object o: a)
		 {
			 System.out.println(((Laptop)o).brand);
		 }
	}

}