package com.corejava.student;

import java.util.Scanner;

import com.corejava.student.exception.StudentNotFoundException;
import com.corejava.student.model.Student;
import com.corejava.student.service.StudentService;

public class Main {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		StudentService studentService = new StudentService();

		while(true) {

			System.out.println("\n--- Student Management System ---");
			System.out.println("1. Add Student");
			System.out.println("2. Update Student");
			System.out.println("3. Delete Student");
			System.out.println("4. Search by Id");
			System.out.println("5. Search by Name");
			System.out.println("6. List All Students");
			System.out.println("7. Exit");

			System.out.println("Enter choice : ");
			int choice = sc.nextInt();

			try {

				switch(choice) {

				case 1: 
					System.out.println("Enter your id : ");
					int id = sc.nextInt();

					System.out.println("Enter your name : ");
					String name = sc.next();

					System.out.println("Enter your age : ");
					int age = sc.nextInt();

					System.out.println("Enter your course : ");
					String course = sc.next();

					studentService.addStudent(new Student(id, name, age, course));
					System.out.println("Student added successfully........");
					break;

				case 2:
					System.out.println("Enter your id : ");
					int id1 = sc.nextInt();

					System.out.println("Enter your updatedName : ");
					String updatedName = sc.next();

					System.out.println("Enter your updatedAge : ");
					int updatedAge = sc.nextInt();

					System.out.println("Enter your updatedCourse : ");
					String updatedCourse = sc.next();

					studentService.updateStudent(id1, updatedName, updatedAge, updatedCourse);
					System.out.println("Student updated successfully");
					break;

				case 3:
					System.out.println("Enter id to delete student : ");
					int deleteId = sc.nextInt();
					studentService.deleteStudent(deleteId);
					System.out.println("Student deleted with the given id");
					break;

				case 4:
					System.out.println("Enter your id : ");
					int fetchId = sc.nextInt();
					System.out.println(studentService.findById(fetchId));
					break;

				case 5:
					System.out.println("Enter your name : ");
					String fetchName = sc.next();
					System.out.println(studentService.findByName(fetchName));
					break;

				case 6:
					studentService.listAllStudents();
					break;

				case 7:
					System.out.println("Exiting..");
					System.exit(0);

				default : 
					System.out.println("Invalid choice!");

				}
			}
			catch(StudentNotFoundException exception) {

				System.out.println(exception.getMessage());
			}
		}
	}
}