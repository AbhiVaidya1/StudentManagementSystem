package com.studentapp;

public class Main {

	public static void main(String[] args) {
		System.out.println("*********** Student Management System **********");

		Student s1; // s1 is ref variable, not an object
		s1 = new Student("Iron Man", 22, "S-1"); // Object creation, Class will be loaded in the memory, 
												// Instance varibale will be created, Constructor will be called
		s1.enrollCourse("Java");
		s1.enrollCourse("DSA");
		s1.enrollCourse("C#");
		
		
		s1.printStudentInfo();
		
		Student s2 = new Student("Steve Rogers", 25, "S-22");
		s2.enrollCourse("Java");
		s2.printStudentInfo();
		
		Student s3 = new Student("Peter Parker", 21, "S-24");
		s3.enrollCourse("Java");
		s3.printStudentInfo();
	}

}
