package com.corejava.student.service;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;
import com.corejava.student.exception.StudentNotFoundException;
import com.corejava.student.model.Student;

public class StudentService {

	private List<Student> students = new ArrayList<>();	
	private final String FILE_NAME = "students.dat";

	public void addStudent(Student student) {

		students.add(student);
		saveToFile();
	}
	public void updateStudent(int id, String name, int age, String course) throws StudentNotFoundException {

		Student s = findById(id);
		s.setName(name);
		s.setAge(age);
		s.setCourse(course);
		saveToFile();
	}
	public void deleteStudent(int id) throws StudentNotFoundException {

		Student s = findById(id);
		students.remove(s);
		saveToFile();
	}
	public Student findById(int id)throws StudentNotFoundException {

		for(Student s : students) {

			if(s.getId() == id) {

				return s;
			}
		}
		throw new StudentNotFoundException("Student not found with the given id : "+id);
	}
	public List<Student> findByName(String name) {

		List<Student> result = new ArrayList<>();

		for(Student s : students) {

			if(s.getName().equalsIgnoreCase(name)) {

				result.add(s);
			}
		}
		return result;
	}

	public void listAllStudents() {

		if(students.isEmpty()) {
			System.out.println("No students found");
		}else {
			for(Student s : students) {
				System.out.println(s);
			}
		}
	}
	public StudentService() {

		loadFromFile();
	}
	private void saveToFile() {

		try(ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))){

			oos.writeObject(students);

		}catch(IOException exception) {

			System.out.println("Error saving file");
		}
	}
	private void loadFromFile() {

		File file = new File(FILE_NAME);
		if(!file.exists()) return;

		try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))){

			students = (ArrayList<Student>) ois.readObject();

		}catch(Exception e) {

			System.out.println("Error loading file");
		}
	}
}