package string;

public class ReplaceString {
	

		public static void main(String[] args) {
			
			String s1 = "I am a java student";
			
		System.out.println(s1.substring(s1.indexOf('j'), s1.lastIndexOf('a')+1));// substring mathod give o/p statring from 1st element but didnt include last element in  o/o)
			System.out.println(s1.replace('v', 'k'));
						
			
		}

	}
// indexOf('j')----> find first occurance of j in string.
// lastIndexOf(a)+1---> here +1 is done because substring method do not consider last element in o/p.
