package Arrays;

public class SumOfOddEvenAndIteration {
public static void main(String[] args) {
	//sum of odd and sum of even
	int oddsum = 0;
	int evensum = 0;
	
	int[]ar= {2,3,4,5,6,7};
	for(int i =0;i<ar.length;i++)
	{
		if(ar[i]%2==0) {
			//System.out.println(ar[i]);// this step is to print even mumber
			evensum = evensum+ar[i];
		}
		else {
			//System.out.println(ar[i]);// this stepis print odd number
			oddsum = oddsum+ar[i];
		}
		
	}
	System.out.println("evensum>>"+evensum);
	System.out.println("oddsum>>"+oddsum);
}
}
