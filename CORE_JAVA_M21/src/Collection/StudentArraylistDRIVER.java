package Collection;

import java.util.ArrayList;

import mocktest.Student;

public class StudentArraylistDRIVER {
public static void main(String[] args) {
	ArrayList al  = new ArrayList();
	
	student s1 = new student(101,"aman");
	student s2 = new student (102,"naman");
	student s3 = new student (103 ,"maman");
	
	al.add(s1);
	al.add(s2);
	al.add(s3);
	System.out.println(al);
	
}
}
