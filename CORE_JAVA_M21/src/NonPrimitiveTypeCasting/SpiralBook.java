package NonPrimitiveTypeCasting;

public class SpiralBook extends boook {
	String book;
	int price;
	private String string;
SpiralBook(String book, int price)
super("xyz",55);
super.write();
this.book=book;
this.price=price;

}
 public void read() {
	 System.out.println("reading");
 }
 public static void main(String[] args) {
	SpiralBook sp = new SpiralBook("abc",7788);
	sp.read();
System.out.println(sp.book);	
System.out.println(sp.price);
}
}