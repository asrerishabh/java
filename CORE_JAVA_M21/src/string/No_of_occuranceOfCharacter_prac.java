package string;

public class No_of_occuranceOfCharacter_prac {
public static void main(String[] args) {
	

	String s= "java programming java oops";
	
	int totallenght = s.length();// counting total length
	int replace_A_Char=s.replace(" ","r" ).length();// length after removing  "a"  with space
	
	int count= totallenght - replace_A_Char;
	
	System.out.println("no of occurance of r :" +count);
	
}
}