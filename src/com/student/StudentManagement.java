package com.student;
import java.util.ArrayList;

public class StudentManagement {
	static ArrayList <String> students = new ArrayList<>();
	public static void main(String[] args) {
		System.out.println("Welcome to Student Managgement System");
		System.out.println("--------------------------");
		
			addStudent("Himal");
			addStudent("Ankit");
			addStudent("Prakriti");
			displayInfo();

			searchStudent("Ankit");

			deleteStudent("Ram");

	}
	public static void addStudent(String name) {
		students.add(name);
		System.out.println(name+"added sucessfully.");
	}
	public static void displayInfo() {
		System.out.println("Student List:");
		for(String student:students) {
			System.out.println(student);
		}
	}

	public static void searchStudent(String name) {
		if(students.contains(name)) {
			System.out.println(name+" found.");
		}
		else {
			System.out.println(name+ " not found.");
		}	
	}
	public static void deleteStudent(String name) {
		if(students.remove(name)) {
			System.out.println(name+" deleted successfully.");
		}
		else {
			System.out.println(name+ " not found.");
		}
	}
}
