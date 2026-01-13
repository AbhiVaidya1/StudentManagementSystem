package com.studentapp;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

import javax.management.RuntimeErrorException;

public class Main3 {

	private static List<Student> studentList; //Static variable can be accessed in the static methods
	
	public static void main(String[] args) {
		System.out.println("*********** Student Management System **********");

		// List of student
		studentList = new ArrayList<Student>();
		
		// Read input from Terminal/console
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter the student name: ");
		String name = scanner.next(); // To read the input in String we use next() method
		System.out.println("The name entered is: "+ name);
		// to read Integer, we use scanner.nextInt();
		System.out.println("Enter the student age: ");
		int age = scanner.nextInt();
		System.out.println("The age entered is: "+ age);
		
		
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
	
