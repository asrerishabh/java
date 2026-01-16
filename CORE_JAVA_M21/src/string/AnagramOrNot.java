package string;
// check progg is anagram or not

//WJP to check wheather a String is Anagram or not

public class AnagramOrNot {
	
	    public static void main(String[] args) {
	        String str1 = "nama";
	        String str2 = "aman";

	        if (isAnagram(str1, str2)) { //  5th ---> call method
	            System.out.println(str1 + " and " + str2 + " are anagrams.");
	        } else {
	            System.out.println(str1 + " and " + str2 + " are NOT anagrams.");
	        }
	    }

	    static boolean isAnagram(String str1, String str2) {
	        str1 = str1.replaceAll("\\s", "").toLowerCase();
	        str2 = str2.replaceAll("\\s", "").toLowerCase();

	        if (str1.length() != str2.length()) { // 1st step length check
	            return false;
	        }

	        char[] arr1 = str1.toCharArray();// 2nd convert string  to char array
	        char[] arr2 = str2.toCharArray();

	        java.util.Arrays.sort(arr1); // 3rd sort
	        java.util.Arrays.sort(arr2);

	        return java.util.Arrays.equals(arr1, arr2);  //4th-- check equal
	    }
	}

//WJP to find unqiue char from a String
