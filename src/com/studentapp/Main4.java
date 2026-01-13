package com.studentapp;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class Main4 {

	private static List<Student> studentList; // Static variable can be accessed in the static methods
	private static Scanner scanner;

	public static void main(String[] args) {
		System.out.println("*********** Student Management System **********");

		// List of student
		studentList = new ArrayList<Student>();
		scanner = new Scanner(System.in);
		while (true) {
			System.out.println("*********** Welcome **********");
			System.out.println("Select an option between 1 to 5...");
			System.out.println("1. Register a Student");
			System.out.println("2. Find Student with Student ID");
			System.out.println("3. List all student information");
			System.out.println("4. List Student information in sorted order");
			System.out.println("5. Exit");

			int option = scanner.nextInt();
			switch (option) {
			case 1:
				enrollStudent(scanner);
				break;
			case 2:
				findStudentById(scanner);
				break;
			case 3:
				printAllStudentData();
				break;
			case 4:
				sortByName();
				break;
			case 5:
				exit();
				break;
			default:
				System.out.println("Invalid option!! Select from option 1 to 5");
			}
		}
	}

	private static void exit() {
		System.out.println("See you soon!!");
		System.exit(0);

	}

	private static void printAllStudentData() {
		if(studentList.size()>0) {
		System.out.println("-----------------Printing all Student Data------------------");
		for(Student student : studentList) {
			student.printStudentInfo();
		}
		System.out.println("-----------------***********-----------------");
	}
		else {
		System.err.println("Student List is Empty !! No Student Record is FOUND");
		}
	}

	private static void findStudentById(Scanner scanner2) {
		Student studentFound = null;
		System.out.println("Enter Student ID:  ");
		String studentID = scanner2.next();
		try {
			studentFound = studentList.stream().filter(student -> student.getStudentID().equalsIgnoreCase(studentID))
					.findFirst()
					.orElseThrow(() -> new RuntimeException("No Data found"));
			} catch (RuntimeException e) {
				System.err.println("Student with ID "+ studentID + " not found!!");
			}
		studentFound.printStudentInfo();
	}

	private static void enrollStudent(Scanner scanner2) {
		System.out.println("Enter studentName (No Numerics & Spl chars)");
		String studentName = scanner2.next();
		System.out.println("Enter StudentID (ex: S-11)");
		String studentID = scanner2.next();
		System.out.println("Enter Age (Numerics only from 19 to 35)");
		int studentAge = scanner2.nextInt();

		Student newStudent = new Student(studentName, studentAge, studentID);
		studentList.add(newStudent);
		while (true) {
			System.out.println("Enter the course (Java, Python,DSA) to be enrolled!!OR Type'Done'to exit");
			String courseName = scanner2.next();
			if (courseName.equalsIgnoreCase("done"))
				break; // to exit from the loop
			newStudent.enrollCourse(courseName);
		}

		newStudent.printStudentInfo();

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
		Comparator<Student> studentNameComparator = (o1, o2) -> o1.getName().compareTo(o2.getName());

		Collections.sort(studentList, studentNameComparator);
		printAllStudentData();
	} // Alternatives for above can be found in copilot chat

	public static Student findStudentById(String StudentID) {
		Student result = null; // Explicit initialization

		try {
			// Student List will be moved to Stream and filter it by student Id
			result = studentList.stream().filter(x -> x.getStudentID().equalsIgnoreCase(StudentID)).findFirst() 
					// As soon as stream finds the student ID, result, will	be printed
					.orElseThrow(() -> new RuntimeException("No Data found!!!")); // If ID is not found, the exception
																					// will be given

		} catch (RuntimeException e) {
			System.err.println("Student with ID " + StudentID + " not found!!");
		}
		return result;
	}

}
