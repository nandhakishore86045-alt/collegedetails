import java.io.*;

class Student{
	int studentId;
	String studentName;

	static String collegeName="bharth college";

	
	Student(int id,String name){
		studentId=id;
		studentName=name;
	}
	static void displaycollege(){
		System.out.println("collegeName"+collegeName);
	}
	void display(){
		
		System.out.println("Student Id :" + studentId);
		System.out.println("Student Name:"+ studentName);
		System.out.println("college name :" + collegeName);
		System.out.println("-------------------------------------");
		
	}
}

class collegedetails{
	public static void main(String []args){
		Student s1=new Student(101,"Sanjay");
		Student s2=new Student(102,"ragul");
		Student s3=new Student(103,"deva");
		
		Student.displaycollege();
		s1.display();
		s2.display();
		s3.display();
	}
}
