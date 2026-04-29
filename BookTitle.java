package edu.monmouth.hw6;

import java.util.Comparator;
import edu.monmouth.library.Book;

public class BookTitle implements Comparator<Book> {
	@Override
	public int compare(Book b1, Book b2) {
		return b1.getTitle().compareTo(b2.getTitle());
	}

}
