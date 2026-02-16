package com.corejava.library;

import java.util.Scanner;
import com.corejava.library.exception.BookNotAvailableException;
import com.corejava.library.model.Book;
import com.corejava.library.model.Student;
import com.corejava.library.service.LibraryService;

public class MainLibrary {

	public static void main(String[] args) throws BookNotAvailableException {

		Scanner sc = new Scanner(System.in);
		LibraryService libraryService = new LibraryService();

		while(true) {

			System.out.println("\n--- Library Management System ---");
			System.out.println("1. Add book");
			System.out.println("2. Update book");
			System.out.println("3. Delete book");
			System.out.println("4. Fetch book by id");
			System.out.println("5. List all books");

			System.out.println("6. Add student");
			System.out.println("7. Update student");
			System.out.println("8. Delete student");
			System.out.println("9. Fetch student by id");
			System.out.println("10. List all students");

			System.out.println("11. Issue book");
			System.out.println("12. Return book");

			System.out.println("13. Exit");

			System.out.println("Enter your choice : ");
			int choice = sc.nextInt();

			switch(choice) {

			case 1: 
				System.out.println("Enter bookId : ");
				int id = sc.nextInt();

				System.out.println("Enter bookName : ");
				String name = sc.next();

				System.out.println("Enter bookAuthor : ");
				String author = sc.next();

				System.out.println("Enter copies : ");
				int copies = sc.nextInt();

				libraryService.addBook(new Book(id, name, author, copies));
				System.out.println("Book added successfully");
				break;

			case 2:
				System.out.println("Enter bookId : ");
				int bookId = sc.nextInt();

				System.out.println("Enter newBookName : ");
				String newBookName = sc.next();

				System.out.println("Enter newBookAuthor : ");
				String newBookAuthor = sc.next();

				System.out.println("Enter newBookCopies : ");
				int newBookCopies = sc.nextInt();

				libraryService.updateBook(bookId, newBookName, newBookAuthor, newBookCopies);
				System.out.println("Book updated successfully");
				break;

			case 3:
				System.out.println("Enter id to delete the book : ");
				int id1 = sc.nextInt();
				libraryService.deleteBookById(id1);
				System.out.println("Book deleted successfully");
				break;

			case 4:
				System.out.println("Enter id to fetch book : ");
				int fetchId = sc.nextInt();
				Book book = libraryService.getBookById(fetchId);
				if(book != null) {

					System.out.println(book);
				}
				break;

			case 5:
				libraryService.listAllBooks();
				break;

			case 6:
				System.out.println("Enter id : ");
				int sid = sc.nextInt();

				System.out.println("Enter name : ");
				String sname = sc.next();

				libraryService.addStudent(new Student(sid, sname));
				break;

			case 7:
				System.out.println("Enter id : ");
				int sId = sc.nextInt();
				System.out.println("Enter new name : ");
				String sName = sc.next();
				libraryService.updateStudent(sId, sName);
				System.out.println("Student updated successfully");
				break;

			case 8:

				System.out.println("Enter id to delete student : ");
				int deleteId = sc.nextInt(); 
				libraryService.deleteStudentById(deleteId);
				System.out.println("Student deleted successfully");
				break;

			case 9:

				System.out.println("Enter id to get student : ");
				int fetchsId = sc.nextInt();
				Student student = libraryService.fetchStudentById(fetchsId);
				if(student != null) {

					System.out.println(student);
				}
				break;

			case 10:
				libraryService.listAllStudents();
				break;

			case 11:
				System.out.println("Enter book id : ");
				int id2 = sc.nextInt();
				System.out.println("Enter student id : ");
				int id3 = sc.nextInt();
				libraryService.issueBook(id2, id3);
				break;

			case 12:
				System.out.println("Enter book id : ");
				int bid = sc.nextInt();
				System.out.println("Enter student id : ");
				int sid1 = sc.nextInt();
				libraryService.returnBook(bid, sid1);
				System.out.println("Book returned");
				break;

			case 13:
				System.out.println("Exiting");
				System.exit(0);

			default : System.out.println("Invalid choice!");
			}
		}
	}
}