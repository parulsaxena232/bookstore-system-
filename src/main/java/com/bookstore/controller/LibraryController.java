package com.bookstore.controller;

import com.bookstore.entity.BorrowRecord;
import com.bookstore.entity.User;
import com.bookstore.service.BorrowService;
import com.bookstore.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class LibraryController {

    @Autowired
    private BorrowService borrowService;

    @Autowired
    private UserService userService;

    @GetMapping("/admin/issued-books")
    public String issuedBooks(Model model) {
        List<BorrowRecord> issuedBooks = borrowService.getAllIssuedBooks();
        model.addAttribute("issuedBooks", issuedBooks);
        return "issued-books";
    }

    @GetMapping("/admin/returned-books")
    public String returnedBooks(Model model) {
        List<BorrowRecord> returnedBooks = borrowService.getAllReturnedBooks();
        model.addAttribute("returnedBooks", returnedBooks);
        return "returned-books";
    }

    @GetMapping("/admin/customers")
    public String customers(Model model) {
        List<User> users = userService.findAllUsers();
        model.addAttribute("users", users);
        return "customers";
    }

    @GetMapping("/my-books")
    public String myBooks(@AuthenticationPrincipal UserDetails userDetails, Model model) {
        User user = userService.findByUsername(userDetails.getUsername());
        List<BorrowRecord> myBorrows = borrowService.getUserBorrows(user.getId());
        model.addAttribute("borrows", myBorrows);
        return "my-books";
    }

    @PostMapping("/borrow/{bookId}")
    public String borrowBook(@PathVariable Long bookId, @AuthenticationPrincipal UserDetails userDetails) {
        User user = userService.findByUsername(userDetails.getUsername());
        borrowService.issueBook(user.getId(), bookId);
        return "redirect:/my-books";
    }

    @PostMapping("/admin/return/{borrowId}")
    public String returnBook(@PathVariable Long borrowId) {
        borrowService.returnBook(borrowId);
        return "redirect:/admin/issued-books";
    }
}
