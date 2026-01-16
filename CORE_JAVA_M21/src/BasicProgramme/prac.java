package BasicProgramme;

import java.util.Arrays;

public class prac {
	
public static void main(String[] args) {

	int a[]= {1,23,4,4,4,5,5667};
for(int i=0;i<=a.length;i++)
{
	for(int j=(i+1);j<a.length;j++)
		
	{
		if(a[i]>a[j])
		{
		int t= a[i];
		a[i]=a[j];
		a[j]=t;
	}
	}
}
	
	System.out.println(Arrays.toString(a));
	

}
}