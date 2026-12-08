package com.librarymanagement;

public class LibraryServiceImpl implements LibraryService {

	BookModel[] books = new BookModel[10];
	int count = 0;

	@Override
	public void create(BookModel book) {
		if (count < books.length) {
			books[count] = book;
			count++;
			System.out.println("Booking added Successfully");
		} else {
			System.out.println("Sorry library is full go for another!!!!!!!!!");
			return;
		}

	}

	@Override
	public void update(int bookId, String bookName, String author, double price, int year) {

		for (int i = 0; i < count; i++) {
			if (bookId == books[i].getBookId()) {
				BookModel book = books[i];
				book.setBookName(bookName);
				book.setAuthor(author);
				book.setPrice(price);
				book.setYear(year);
				System.out.println("Book Updated successfully");
				return;
			}
		}

	}

	@Override
	public void delete(int bookId) {
		System.out.println("request for delete!!!");
		for (int i = 0; i < count; i++) {
			if (bookId == books[i].getBookId()) {
				for (int j = i; j < count - 1; j++) {
					books[j] = books[j + 1];
				}
				books[count - 1] = null;
				count--;
				return;
			}
		}

	}

	@Override
	public void findById(int bookId) {
		System.out.println("===================================");
		System.out.println("request for finding a book by id");
		boolean flag = false;
		for (int i = 0; i < count; i++) {
			if (bookId == books[i].getBookId()) {
				books[i].displayBook();
				flag = true;
				return;
			}
		}
		if(!flag) {
			System.out.println("Book not found please provide valid bookID");
		}
		System.out.println("===================================");
	}

	@Override
	public void findAll() {
		System.out.println("===================================");
		for(int i=0;i<count;i++) {
			BookModel book = books[i];
			book.displayBook();
		}
		System.out.println("===================================");


	}

}
