package Arrays;

import java.util.Arrays;

public class SortedArrays__prac {
public static void main(String[] args) {
	int ar[]= {3,45,245,67,443,67,1};
	// reverse array,swap number,sort array same logic
	
	int t =0; 
	for(int i=0;i<=ar.length;i++)
	{
		for(int j=(i+1);j<ar.length;j++)
		{    // // same process in sorted arrays and reverse array
			if(ar[i]>ar[j])
			{
				t=ar[i];
				ar[i]=ar[j];
				ar[j]=t;
			}
		}
	}
System.out.print(Arrays.toString(ar));
	
	
}
}
