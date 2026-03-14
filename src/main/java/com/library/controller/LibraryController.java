package com.library.controller;

import com.library.model.Book;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

@RestController
public class LibraryController {

    private List<Book> bookList = new ArrayList<>();

    @GetMapping("/welcome")
    public String welcome() {
        return "Welcome to the Online Library System!";
    }

    @GetMapping("/count")
    public int count() {
        return 150;
    }

    @GetMapping("/price")
    public double price() {
        return 299.99;
    }

    @GetMapping("/books")
    public List<String> getBooks() {
        return Arrays.asList("The Great Gatsby", "To Kill a Mockingbird", "1984", "Pride and Prejudice", "The Catcher in the Rye");
    }

    @GetMapping("/books/{id}")
    public String getBookById(@PathVariable Long id) {
        return "Book Details - ID: " + id + ", Title: Sample Book, Author: Sample Author, Price: $29.99";
    }

    @GetMapping("/search")
    public String search(@RequestParam String title) {
        return "Searching for book with title: " + title;
    }

    @GetMapping("/author/{name}")
    public String getAuthor(@PathVariable String name) {
        return "Author: " + name + " - Books available in our library";
    }

    @PostMapping("/addbook")
    public ResponseEntity<?> addBook(@RequestBody Book book) {
        try {
            bookList.add(book);
            Map<String, String> response = new HashMap<>();
            response.put("message", "Book added successfully: " + book.getTitle());
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }

    @GetMapping("/viewbooks")
    public List<Book> viewBooks() {
        return bookList;
    }
}
