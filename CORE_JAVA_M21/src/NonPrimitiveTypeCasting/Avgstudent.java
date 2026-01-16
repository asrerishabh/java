package NonPrimitiveTypeCasting;

public class Avgstudent {
 
 public static void average(int a, int b, int c) {
  int avg = ( a + b + c ) / 3;
  System.out.println(avg);
  
  int diff1 = (avg - a);
  int diff2 = (avg - b);
  int diff3 = (avg - c);
  
  System.out.println("Difference of 1st number is " + diff1);
  System.out.println("Difference of 2nd number is " + diff2);
  System.out.println("Difference of 3rd number is " + diff3);
 }
 
 public static void main(String[] args) {
  average(10,20,30);
 }
}