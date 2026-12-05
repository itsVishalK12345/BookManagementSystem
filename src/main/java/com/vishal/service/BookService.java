package com.vishal.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.DeleteMapping;

import com.vishal.entity.Book;
import com.vishal.repository.BookRepository;

@Service
public class BookService{
	private BookRepository repo;
	
	
	private BookService(BookRepository repo) {
		super();
		this.repo = repo;
	}


	public String addBook(Book book) {
		repo.save(book);
	 return "Book Added Successfully.";
	}
	
	
	public Book getBookByName(String bookName) {
		return repo.findByTitle(bookName).orElseThrow(()->new RuntimeException("Book is not Found on This Title."));
	}
	
	
	public Book getBookById(Long id) {
		return repo.findById(id).orElseThrow(()->new RuntimeException("Book is Not Available on this Id."));
	}
	
	public Book updateBookById(Book book,Long id) {
		Book bookDb=repo.findById(id).orElseThrow();
		if(book.getTitle()!=null) {
			bookDb.setTitle(book.getTitle());
		}
		 if(book.getAuthor()!=null) {
			 bookDb.setAuthor(book.getAuthor());
		}
		 if(book.getCategory()!=null) {
			bookDb.setCategory(book.getCategory());
		}
		 if(book.getDescription()!=null) {
			bookDb.setDescription(book.getDescription());
		}
		 if(book.getPrice()!=null) {
			bookDb.setPrice(book.getPrice());
		}
	     if(book.getAvailable()!=null) {
			bookDb.setAvailable(book.getAvailable());
		}
		return repo.save(bookDb);
	}
	
	public String deleteBookById(Long id) {
		repo.deleteById(id);
		return " ID "+id+" Book is Deleted. ";
	}
	public List<Book> getAllBook() {
	    return repo.findAll();
	}
	
}


