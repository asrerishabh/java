package Arrays;

public class Consucutivedifference {
	public static void main(String[] args) {
		int[] arr = {1,3,5,12,15,16};
		int pos=0;
		int neg=0;
		for(int i = 0;i<arr.length;i++)	
		{
			if(arr[i]%2==0)
			{
				pos++;
			}
			else {
				neg++;
			}
		}
		System.out.println("pos "+pos);
		System.out.println("neg " +neg);
	}

}
