package ImpQuestion;

public class FIbonnachi {
public static void main(String[] args) {
	int n= 10, firstnum=0,secondnum=1;
	int nextnum;
	for(int i = 1;i<=n;i++)
	{
		System.out.println(firstnum + (",  "));
		nextnum = firstnum + secondnum;
		firstnum=secondnum;
		secondnum= nextnum;
		
			
			
		}
		
	}
}

