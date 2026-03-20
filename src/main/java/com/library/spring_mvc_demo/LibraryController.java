package com.library.spring_mvc_demo;

import com.library.spring_mvc_demo.model.Book;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
public class LibraryController {

    private List<Book> addedBooks = new ArrayList<>();

    @GetMapping("/welcome")
    public String welcome() { return "Welcome to the Online Library System!"; }

    @GetMapping("/count")
    public int totalBooks() { return 150; }

    @GetMapping("/price")
    public double bookPrice() { return 499.99; }

    @GetMapping("/books")
    public List<String> getAllBooks() {
        return Arrays.asList("Clean Code","Pragmatic Programmer","Design Patterns","Effective Java","Head First Java");
    }

    @GetMapping("/books/{id}")
    public Book getBookById(@PathVariable int id) {
        List<Book> books = Arrays.asList(
            new Book(1,"Clean Code","Robert C. Martin",599.00),
            new Book(2,"Pragmatic Programmer","Andrew Hunt",699.00),
            new Book(3,"Design Patterns","Gang of Four",799.00),
            new Book(4,"Effective Java","Joshua Bloch",649.00),
            new Book(5,"Head First Java","Kathy Sierra",549.00)
        );
        for(Book b:books) { if(b.getId()==id) return b; }
        return null;
    }

    @GetMapping("/search")
    public String searchBook(@RequestParam String title) { return "Searching for: " + title; }

    @GetMapping("/author/{name}")
    public String getAuthor(@PathVariable String name) { return "Books by: " + name + " are available!"; }

    @PostMapping("/addbook")
    public String addBook(@RequestBody Book book) { addedBooks.add(book); return "Book added: " + book.getTitle(); }

    @GetMapping("/viewbooks")
    public List<Book> viewBooks() { return addedBooks; }
}