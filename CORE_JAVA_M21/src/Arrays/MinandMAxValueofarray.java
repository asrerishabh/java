package Arrays;

public class MinandMAxValueofarray {
public static void main(String[] args) {
/*	int arr[]= {12,13,4,1,0,-10};
	int smallest =arr[0],largest=arr[0];
	for(int i=0;i<arr.length;i++) 
	{
		if(arr[i]<smallest)
			smallest=arr[i];
		if(arr[i]>largest)
			largest=arr[i];
			
	}
	System.out.println("smallest ="+smallest);
	System.out.println("largest ="+ largest);
}
}*/

int a []= {2,3,4,5,95,6,-7};
int smallest =a[0];
int larg = a[0];
for(int i =0;i<a.length;i++)
{
	if(a[i]<smallest)
		smallest =a[i];
	if(a[i]>larg)
		larg=a[i];
}


System.out.println(smallest);
System.out.println(larg);
}
}