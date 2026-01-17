package com.bookstore.controller;

import com.bookstore.entity.Book;
import com.bookstore.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class HomeController {

    @Autowired
    private BookService bookService;

    @GetMapping("/")
    public String home(Model model) {
        // Get featured books (first 4 books)
        List<Book> featuredBooks = bookService.getAllBooks();
        if (featuredBooks != null && featuredBooks.size() > 4) {
            featuredBooks = featuredBooks.subList(0, 4);
        }
        model.addAttribute("featuredBooks", featuredBooks);
        return "index";
    }
}

