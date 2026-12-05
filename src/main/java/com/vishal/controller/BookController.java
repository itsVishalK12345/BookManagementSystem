package com.vishal.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vishal.entity.Book;
import com.vishal.service.BookService;
@RestController
@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("/book")
public class BookController {
    
	private BookService service;
	
	
	public  BookController(BookService service) {
		super();
		this.service = service;
	}


	@PostMapping
	public String addBook(@RequestBody Book book) {
	   return service.addBook(book);
	}
	
	@GetMapping("/bookN/{name}")
	public Book getBookByName(@PathVariable String name){
		  return service.getBookByName(name);
	}
	
	@GetMapping("/{id}")
	public Book getBookById(@PathVariable Long id) {
		return service.getBookById(id);
	}
	
	@PatchMapping("/{id}")
     public  Book updateBook(@RequestBody Book book,@PathVariable Long id) {
		return service.updateBookById(book, id);
	}
	
	@DeleteMapping("/{id}")
	public String deleteBookById(@PathVariable Long id) {
		return service.deleteBookById(id);
	}
	@GetMapping("/getAllBook")
	public List<Book> getAllBook() {
	    return service.getAllBook();
	}
	
	
	
}
