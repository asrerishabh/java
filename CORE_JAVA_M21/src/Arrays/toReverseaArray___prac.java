package Arrays;

import java.util.Arrays;

public class toReverseaArray___prac {
	
	public static void main(String[] args) {
		int ar []= {2,3,1,34,56,67,88,55,99};
		
		int i =0, j=ar.length-1;
		while(i<j)
		{
			int t= ar[i];   // store in temporaray t
			ar[i]=ar[j];
			ar[j]=t;
			i++;
			j--;
		}
	System.out.println(Arrays.toString(ar));
		
	}
	/*
		  System.out.println(" after reversing");
	for(int i =ar.length-1;i>=0;i--)
	{
		
		System.out.print(ar[i]+ "  ");
	}
*/
}

