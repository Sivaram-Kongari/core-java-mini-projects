package com.corejava.library.model;

import java.io.Serializable;

public class Book implements Serializable {

	private int id;
	private String name;
	private String author;
	private int copies;

	public Book(int id, String name, String author, int copies) {
		super();
		this.id = id;
		this.name = name;
		this.author = author;
		this.copies = copies;
	}

	public int getId() {
		return id;
	}
	public String getName() {
		return name;
	}
	public int getCopies() {
		return copies;
	}
	public void issueBook() {
		copies--;
	}
	public void returnBook() {
		copies++;
	}

	@Override
	public String toString() {
		return "Book [id=" + id + ", name=" + name + ", author=" + author + ", copies=" + copies + "]";
	}
}