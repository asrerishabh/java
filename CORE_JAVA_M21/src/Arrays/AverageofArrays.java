package Arrays;


public class AverageofArrays {
	
	public static void main (String[] args)
	{
		int ar[]= {23,4,56,77,8};
		int sum=0;
         for(int i=0;i<ar.length;i++)
         {
        	 sum= sum+ar[i];
         }
         System.out.println("average :" +sum/ar.length);
	
/*double sum =0;
//}
for(double element :marks) 
{
	sum = sum+ element;
}
 System.out.println(sum/marks.length);/*/
		
	}
}


