package com.klu.controller;

import com.klu.model.Book;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
public class LibraryController {

    List<Book> list = new ArrayList<>();

    // 1. Welcome
    @GetMapping("/welcome")
    public String welcome() {
        return "Welcome to Library System";
    }

    // 2. Count
    @GetMapping("/count")
    public int count() {
        return 100;
    }

    // 3. Price
    @GetMapping("/price")
    public double price() {
        return 499.99;
    }

    // 4. Books list
    @GetMapping("/books")
    public List<String> books() {
        return Arrays.asList("Java", "Python", "Spring");
    }

    // 5. Book by ID
    @GetMapping("/books/{id}")
    public String getBook(@PathVariable int id) {
        return "Book ID: " + id;
    }

    // 6. Search
    @GetMapping("/search")
    public String search(@RequestParam String title) {
        return "Searching for: " + title;
    }

    // 7. Author
    @GetMapping("/author/{name}")
    public String author(@PathVariable String name) {
        return "Books by Author: " + name;
    }

    // 8. Add book
    @PostMapping("/addbook")
    public String addBook(@RequestBody Book b) {
        list.add(b);
        return "Book Added Successfully";
    }

    // 9. View books
    @GetMapping("/viewbooks")
    public List<Book> viewBooks() {
        return list;
    }
}