package com.student;
import java.util.ArrayList;

public class StudentManagement {
	static ArrayList <String> students = new ArrayList<>();
	public static void main(String[] args) {
		System.out.println("Student Managgement System");
		System.out.println("--------------------------");
		
			addStudent("Himal");
			addStudent("Ankit");
			addStudent("Prakriti");
			displayInfo();
			searchStudent("Ankit");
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
}
