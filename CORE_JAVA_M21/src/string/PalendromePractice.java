package string;

public class PalendromePractice {
	public static void main(String[] args) {
		
        String s = "level";
        String rev = "";
        // Corrected loop condition: i >= 0
        for (int i = s.length() - 1; i >= 0; i--) {
            rev = rev + s.charAt(i);
        }

        if (s.toLowerCase().equals(rev.toLowerCase())) {
            System.out.println("palindrome");
        } else {
            System.out.println("not palindrome");
        }
    }
}

	

