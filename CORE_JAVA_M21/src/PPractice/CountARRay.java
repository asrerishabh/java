package PPractice;

public class CountARRay {
	public static void main(String[] args) {
		int ar[] = { 3, 4, 56, 76, 77 };
		int evencount = 0;
		int oddcount = 0;

		for (int i = 0; i < ar.length; i++) {
			if (ar[i] % 2 == 0) {
				evencount++;

			} else {
				oddcount++;
			}
		}

		System.out.println("evencount==" + evencount);
		System.out.println("oddcount==" + oddcount);
	}
}
