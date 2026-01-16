package string;

public class PrintUnqiueChar {

    static void uniqueCharInAString(String s1) {
        for (int i = 0; i < s1.length(); i++) {
            int count = 0;
            char c = s1.charAt(i);
            // Count occurrences of character c in s1
            for (int j = 0; j < s1.length(); j++) {
                if (c == s1.charAt(j)) {
                    count++;
                }
            }
            // Print the character if it appears only once
            if (count == 1) {
                System.out.println(c);
            }
        }
    }

    public static void main(String[] args) {
    	PrintUnqiueChar.uniqueCharInAString("Apple");
    }
} 

 

