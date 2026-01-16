package string;

import java.util.Arrays;

public class AnagramPractice {
public static void main(String[] args) {
	String s1 = "peek";
	String s2 = "keep";		
	if(isAnagram(s1,s2))
	{
		System.out.println(s1+ "and" +s2+ " are anagrm");
	}
	else
	{
		System.out.println("not anagram");
    }

    }
     public static  boolean isAnagram(String s1, String s2)
 {
	 if(s1.length()!=s2.length())  // 1st step checking length
	 {
		 return false;
	 }
	 else// 2nd step check anagram or not
		 
	 {
		 char ch1 []= s1.toCharArray();  // 2(i)--convert to charARRAY
		 char ch2 []= s2.toCharArray();
	
		 Arrays.sort(ch1);                // 2(ii)-- then sort
		 Arrays.sort(ch2);
		 
		 if(Arrays.equals(ch1,ch2))         // 2(iii)-- check they are equal or not
		 {
			 return true;                             
		 
		 }
		 else
		 {
			 return false;
		 }
		 
	 }
	 
 }



}
