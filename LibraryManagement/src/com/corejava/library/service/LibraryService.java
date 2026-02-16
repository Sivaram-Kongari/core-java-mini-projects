package com.corejava.library.service;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.HashMap;
import java.util.Map;
import com.corejava.library.exception.BookNotAvailableException;
import com.corejava.library.model.Book;
import com.corejava.library.model.Student;

public class LibraryService {

	private Map<Integer, Book> books = new HashMap<>();
	private Map<Integer, Student> students = new HashMap<>();
	private final String FILE_NAME = "library.dat";

	public void addBook(Book book) {

		books.put(book.getId(), book);
		saveToFile();
	}
	public void updateBook(int id, String name, String author, int copies) {

		Book book = books.get(id);
		System.out.println(book);
		if(book == null) {

			System.out.println("Book not found");
			return;
		}
		books.put(id, new Book(id, name, author, copies));
		saveToFile();
	}
	public void deleteBookById(int id) {

		if(books.remove(id) != null) {

			saveToFile();
		}
		else {

			System.out.println("Book not found");
		}
	}
	public Book getBookById(int id) {

		Book book = books.get(id);
		if(book == null) {

			System.out.println("Book is not available with the given id : "+id);
		}
		return book;
	}
	public void listAllBooks() {

		for(Book b : books.values()) {

			System.out.println(b);
		}
	}
	public void addStudent(Student student) {

		students.put(student.getId(), student);
		saveToFile();
	}
	public void updateStudent(int id, String name) {

		Student student = students.get(id);
		if(student == null) {

			System.out.println("Student not found");
			return;
		}
		student.setName(name);
		saveToFile();
	}
	public void deleteStudentById(int id) {

		if(students.remove(id) != null) {

			saveToFile();
		}
		else {

			System.out.println("Student not found");
		}
	}
	public Student fetchStudentById(int id) {

		Student student = students.get(id);
		if(student == null) {

			System.out.println("student not found with the given id");
		}
		return student;
	}
	public void listAllStudents() {

		for(Student s : students.values()) {

			System.out.println(s);
		}
	}
	public void issueBook(int bookId, int studentId) throws BookNotAvailableException {

		Book book = books.get(bookId);
		Student student = students.get(studentId);

		if(book == null || student == null) {

			System.out.println("Book or Student not found");
			return;
		}
		if(book.getCopies() <= 0) {

			throw new BookNotAvailableException("Book not available");
		}
		book.issueBook();
		student.issueBook(book);
		saveToFile();
	}
	public void returnBook(int bookId, int studentId) {

		Book book = books.get(bookId);
		Student student = students.get(studentId);

		if(book == null || student == null) {

			System.out.println("Book or Student not found");
			return;
		}
		student.returnBook(book);
		book.returnBook();
		saveToFile();
	}

	public LibraryService() {

		loadToFile();
	}

	private void saveToFile() {

		try(ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))){

			oos.writeObject(books);
			oos.writeObject(students);
		}
		catch(IOException exception) {

			System.out.println("Error saving data...");
		}
	}

	private void loadToFile() {

		File file = new File(FILE_NAME);
		if(!file.exists()) return;

		try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))){

			books = (HashMap<Integer, Book>) ois.readObject();
			students = (HashMap<Integer, Student>) ois.readObject();
		}
		catch (Exception exception) {

			System.out.println("Error loading data");
		}
	}
}