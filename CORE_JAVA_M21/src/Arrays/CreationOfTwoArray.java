package Arrays;

public class CreationOfTwoArray {
public static void main(String[] args) {
	int a []= {2,3,4,5,6,7,8};
	int evencount = 0;
	 int oddcount= 0;
	
	 for(int i = 0;i<a.length;i++)
	 {
		 if(a[i]%2==0)
		 {
			 evencount++;
		 }
		 else
		 {
			 oddcount++;
		 }
	 }
	int evenarr[]=new int [evencount];
	int oddarr[]= new int[oddcount];
	int evenindex =0;
	int oddindex =0;
	for(int i=0;i<a.length;i++)
	{
		if(a[i]%2==0)
		{
			evenarr[evenindex]=a[i];
			evenindex++;
		}
		else
		{
			oddarr[oddindex] =a[i];
			oddindex++;
		}
	}
	System.out.println("even");
	for(int i=0;i<evenarr.length;i++)
	{
		System.out.println(evenarr[i]);
	}
	System.out.println("odd");
	for(int i=0;i<oddarr.length;i++)
	{
		System.out.println(oddarr[i]);
	}
	
	
}
}