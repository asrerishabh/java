package BasicProgramme;

public class fibonacciSeries {
	
public static void main(String[] args) {
	
		int n= 10,firstnum=0,secondnum=1;
		int nextNum;
		for(int i=1;i<n;i++)
		{
			System.out.println(firstnum + ", ");
			nextNum = firstnum + secondnum;
			firstnum=secondnum;
			secondnum= nextNum;
			
			
		}
}
}
