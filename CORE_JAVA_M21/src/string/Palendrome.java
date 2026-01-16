package string;  // a reverse of that string is same as orignal string ex rotor , radar ( check lowercase and upper case)

public class Palendrome {

	public static boolean palendrome(String s) {
		int i=0 , j = s.length()-1;
		
		while(i<j) {
			if(!(s.charAt(i)==s.charAt(j))) {
				return false;
			}
			i++;
			j--;
		}
		return true;
	}
		
	public static void main(String[] args) {
		
		System.out.println(palendrome("NamaN"));
	}
}


