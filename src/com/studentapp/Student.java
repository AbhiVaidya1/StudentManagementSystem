package com.studentapp;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Student {

	// These are instance variables, not inside method, mentioned in the class
	private String name; // Default val is null
	private int age; // Default val is 0
	private String studentID; // Null
	private List<String> courses;

	// below Constructor generated from right -click ->Source->Generate Constructor
	// using Fields
	public Student(String name, int age, String studentID) {
		super(); // Super keyword used call parent class Constructor, in this case its "Object" class,
					// super has to be 1st line of the method

		if (validateAge(age) && validateName(name) && validateStudentID(studentID)) {
			this.name = name; // When local variables and instance variables have same name, "this" keyword
								// differentiates them
			this.age = age;
			this.studentID = studentID;
			// Initialization of courses
			courses = new ArrayList<String>();
		}
	}

	public void enrollCourse(String course) {
		if (validateCourseName(course)) {
			if (!courses.contains(course)) {
				courses.add(course); // ArrayList is not Idempotent i.e., allows Duplicate elements
				System.out.println("Student is enrolled to " + course + " successfully!!");

			} else {
				System.err.println("Student is already enrolled to the Course " + course);
			}
		}
	}

	public void printStudentInfo() {
		System.out.println();
		System.out.println("============ Student Information ===========");
		System.out.println("Student Name: " + name);
		System.out.println("Student Age: " + age);
		System.out.println("Student Id: " + studentID);
		System.out.println("Enrolled For: " + courses);
	}

	// right click ->Source->Generate toString() //To get the values of the instance
	// variable
	@Override
	public String toString() {
		return "Student [name=" + name + ", age=" + age + ", studentID=" + studentID + ", courses=" + courses + "]";
	}

	// Validation methods
	public boolean validateAge(int age) {
		if (age >= 19 && age <= 35) {
			return true;
		} else {
			System.err.println("Invalid age!! Student Age needs to be between 19 and 35");
			return false;
		}

	}

	public boolean validateName(String name) {
		// kajal KAJAL Kajal KaJAL Talreja
		String nameRegex = "^[a-zA-Z\\s]+$";
		Pattern namePattern = Pattern.compile(nameRegex);
		Matcher nameMatcher = namePattern.matcher(name);

		if (nameMatcher.matches()) {
			return true;
		} else {
			System.err.println("Invalid Name!! Please enter alphabets only");
			return false;
		}

	}

	public boolean validateStudentID(String studentId) {
		String studentIDRegex = "S-[0-9]+$"; // S-123
		Pattern studentIDPattern = Pattern.compile(studentIDRegex);
		Matcher studentIdMatcher = studentIDPattern.matcher(studentId);

		if (studentIdMatcher.matches()) {
			return true;
		} else {
			System.err.println("Invalid Student ID... Use the format S-123");
			return false;
		}

	}

	public boolean validateCourseName(String course) {
		if (course.equalsIgnoreCase("Java") || course.equalsIgnoreCase("DSA") || course.equalsIgnoreCase("Python")) {
			return true;
		} else {
			System.err.println("Invalid Course Name!! Please select courses from the List!! [Java, DSA, Python]");
			return false;
		}
	}
	
	// To add getters -> Rightclick inside source code, Click Source->Select Getters and Setters
	// Select the objects to "Select Getters" or "Select Setters" CLick Generate button

	public String getName() {
		return name;
	}

	public int getAge() {
		return age;
	}

	public String getStudentID() {
		return studentID;
	}

	public List<String> getCourses() {
		return courses;
	}

}
