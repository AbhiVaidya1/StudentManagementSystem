package com.studentapp;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import javax.management.RuntimeErrorException;

public class Main2 {

	private static List<Student> studentList; //Static variable can be accessed in the static methods
	
	public static void main(String[] args) {
		System.out.println("*********** Student Management System **********");

		// List of student
		studentList = new ArrayList<Student>();
		
		
		Student s1; // s1 is ref variable, not an object
		s1 = new Student("Iron Man", 22, "S-1"); // Object creation, Class will be loaded in the memory, 
												// Instance varibale will be created, Constructor will be called
		s1.enrollCourse("Java");
		s1.enrollCourse("DSA");
		s1.enrollCourse("C#");
		
		Student s2 = new Student("Steve Rogers", 25, "S-22");
		s2.enrollCourse("Java");
		
		
		Student s3 = new Student("Peter Parker", 21, "S-24");
		s3.enrollCourse("Python");
		
		Student s4 = new Student("Ant Man", 24, "S-26");
		s3.enrollCourse("Python");
		
		
		// Adding student objects to the List
		studentList.add(s1);
		
		studentList.add(s2);
		studentList.add(s3);
		studentList.add(s4);
		
		// To get the student by his/her id
		Student result = findStudentById("S-1");
		//Student result = findStudentById("S-90"); // To see exception, Uncomment this
		System.out.println("Result: "+result);
		
		//Sorting
		sortByName();
	}
	
	private static void sortByName() {
//		Comparator<Student> studentNameComparator = new Comparator<Student>() {
//			
//			// below code comes by default after creating Comparator Object
//			@Override
//			public int compare(Student o1, Student o2) {
//				// TODO Auto-generated method stub
//				return o1.getName().compareTo(o2.getName());
//			}
//		};
		// Alternative to above method is using Lambda expressions
		Comparator<Student> studentNameComparator = (o1,o2) -> o1.getName().compareTo(o2.getName());
		
		Collections.sort(studentList,studentNameComparator);
		System.out.println(studentList);
	} // Alternatives for above can be found in copilot chat
	

	public static Student findStudentById(String StudentID) {
		Student result = null; //Explicit initialization
		
		try {
		// Student List will be moved to Stream and filter it  by student Id
		result = studentList.stream().filter(x -> x.getStudentID().equalsIgnoreCase(StudentID))
		.findFirst() // As soon as stream finds the student ID, result will be printed as shown in 41th Line
		.orElseThrow(()-> new RuntimeException("No Data found!!!")); // If ID is not found, the exception will be given
		
		}
		catch (RuntimeException e) {
		System.err.println("Student with ID "+StudentID+" not found!!");	
		}
		return result;
	}
	
	
	
}	
	
