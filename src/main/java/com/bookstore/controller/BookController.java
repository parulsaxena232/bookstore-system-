package com.bookstore.controller;

import com.bookstore.entity.Book;
import com.bookstore.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class BookController {

    @Autowired
    private BookService bookService;

    @GetMapping("/books")
    public String listBooks(@RequestParam(required = false) String search,
                           @RequestParam(required = false) String category,
                           Model model) {
        List<Book> books;
        
        if (search != null && !search.trim().isEmpty()) {
            books = bookService.searchBooks(search);
            model.addAttribute("search", search);
        } else if (category != null && !category.trim().isEmpty()) {
            books = bookService.getBooksByCategory(category);
            model.addAttribute("category", category);
        } else {
            books = bookService.getAvailableBooks();
        }
        
        // Ensure books list is never null
        if (books == null) {
            books = bookService.getAllBooks();
        }
        
        model.addAttribute("books", books);
        return "books";
    }
}

