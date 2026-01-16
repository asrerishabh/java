package BasicProgramme;
//wAJP PRINT first 10 oddnum
public class printFirst10Oddnum {
public static void main(String[] args) {
	int count=1;
	int num=1;
	do {
		System.out.println(num);
		num=num+2;
		count++;
	}while(count<=100);
}
}
