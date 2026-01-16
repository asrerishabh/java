package Arrays;

public class DuplicateArray_prac {
public static void main(String[] args) {
	int a[]= { 23,323,23,40,40,35,46,45};
	for(int i = 0;i<=a.length;i++)
	{
		for(int j=(i+1);j< a.length;j++)
			{
			if(a[i]==a[j])
			{
				System.out.println("duplicate " +a[i]);
			}
			}
	}
}
}
// double for loop for ---sorted arrays and duplicate