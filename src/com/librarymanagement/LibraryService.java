package com.librarymanagement;

public interface LibraryService {

	public void create(BookModel book);
	public void update(int bookId, String bookName,String author,double price,int year);
	public void delete(int bookId);
	public void findById(int bookId);
	public void findAll();
}
