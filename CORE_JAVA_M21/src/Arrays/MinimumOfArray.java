package Arrays;

public class MinimumOfArray {
public static void main(String[] args) {
	 
	 int[]a = {963,4000,5,6,7,33,4,1};
	 int minArray=a[0];
	 for(int i = 0; i<a.length;i++)
	 {
		 if(a[i]<minArray)
		 {
			
			 minArray = a[i];
		 }
	 }
	 System.out.println("minArray="+ minArray);
	 
}
}
