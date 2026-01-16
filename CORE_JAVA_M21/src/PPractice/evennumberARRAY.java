package PPractice;

public class evennumberARRAY {
	public static void main(String[] args) {
		int evensum = 0;
		int oddsum = 0;
		int even = 0;
		int odd = 0;
		int ar[] = { 3, 4, 56, 76, 77 };
		for (int i = 0; i < ar.length; i++) {
			if (ar[i] % 2 == 0) {
				even++;
				evensum = evensum + ar[i];

			} else {
				odd++;
				oddsum = oddsum + ar[i];
			}
		}
		System.out.println(even);
		System.out.println(odd);
		System.out.println("evensum " + evensum);
		System.out.println("oddsum" + oddsum);
	}
}
