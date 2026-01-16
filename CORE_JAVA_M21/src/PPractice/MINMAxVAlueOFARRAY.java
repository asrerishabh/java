package PPractice;

public class MINMAxVAlueOFARRAY {
public static void main(String[] args) {
	int ar[]= {2,3,4,55,5,6,7};
	int minVAlue =ar[0];
	int maxValue=ar[0];
	for(int i=0;i<ar.length;i++)
	{
		if(ar[i]<minVAlue)
		{
			minVAlue= ar[i];
		}
		if(ar[i]<maxValue)
		{
			maxValue=ar[i];
		}
	}
	System.out.println(minVAlue);
	System.out.println(maxValue);
}
}
