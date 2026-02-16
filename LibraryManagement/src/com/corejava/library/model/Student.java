package com.corejava.library.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Student implements Serializable {

	private int id;
	private String name;

	private List<Book> issuedBooks = new ArrayList<>();

	public Student(int id, String name) {
		super();
		this.id = id;
		this.name = name;
	}

	public int getId() {
		return id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public List<Book> getIssuedBooks() {
		return issuedBooks;
	}
	public void issueBook(Book book) {
		issuedBooks.add(book);
	}
	public void returnBook(Book book) {
		issuedBooks.remove(book);
	}

	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + ", issuedBooks=" + issuedBooks + "]";
	}
}