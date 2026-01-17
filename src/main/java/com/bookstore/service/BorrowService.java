package com.bookstore.service;

import com.bookstore.entity.Book;
import com.bookstore.entity.BorrowRecord;
import com.bookstore.entity.User;
import com.bookstore.repository.BookRepository;
import com.bookstore.repository.BorrowRepository;
import com.bookstore.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
public class BorrowService {

    @Autowired
    private BorrowRepository borrowRepository;

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private UserRepository userRepository;

    @Transactional
    public BorrowRecord issueBook(Long userId, Long bookId) {
        User user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));
        Book book = bookRepository.findById(bookId).orElseThrow(() -> new RuntimeException("Book not found"));

        if (book.getStockQuantity() <= 0) {
            throw new RuntimeException("Book is out of stock");
        }

        book.setStockQuantity(book.getStockQuantity() - 1);
        bookRepository.save(book);

        BorrowRecord record = new BorrowRecord();
        record.setUser(user);
        record.setBook(book);
        record.setIssueDate(LocalDate.now());
        record.setDueDate(LocalDate.now().plusDays(14)); // 2 weeks borrow period
        record.setStatus(BorrowRecord.BorrowStatus.ISSUED);

        return borrowRepository.save(record);
    }

    @Transactional
    public BorrowRecord returnBook(Long borrowId) {
        BorrowRecord record = borrowRepository.findById(borrowId).orElseThrow(() -> new RuntimeException("Record not found"));
        
        if (record.getStatus() == BorrowRecord.BorrowStatus.RETURNED) {
            throw new RuntimeException("Book already returned");
        }

        record.setReturnDate(LocalDate.now());
        record.setStatus(BorrowRecord.BorrowStatus.RETURNED);

        // Calculate fine if overdue
        if (record.getReturnDate().isAfter(record.getDueDate())) {
            long daysOverdue = ChronoUnit.DAYS.between(record.getDueDate(), record.getReturnDate());
            BigDecimal fine = BigDecimal.valueOf(daysOverdue * 1.0); // $1 per day fine
            record.setFineAmount(fine);
            
            // Deduct from user balance or add to balance as debt? 
            // Let's assume balance is wallet, so we deduct.
            // Or if balance is "Amount Due", we add.
            // User asked for "Balance amount", usually means money they have or owe.
            // Let's assume it's "Outstanding Balance" (Debt) for simplicity in a library context usually,
            // OR "Wallet Balance" in a paid context.
            // Given "Bookstore", let's assume it's a Wallet.
            
            User user = record.getUser();
            BigDecimal currentBalance = user.getBalance() != null ? user.getBalance() : BigDecimal.ZERO;
            user.setBalance(currentBalance.subtract(fine));
            userRepository.save(user);
        }

        Book book = record.getBook();
        book.setStockQuantity(book.getStockQuantity() + 1);
        bookRepository.save(book);

        return borrowRepository.save(record);
    }

    public List<BorrowRecord> getAllIssuedBooks() {
        return borrowRepository.findByStatus(BorrowRecord.BorrowStatus.ISSUED);
    }

    public List<BorrowRecord> getAllReturnedBooks() {
        return borrowRepository.findByStatus(BorrowRecord.BorrowStatus.RETURNED);
    }

    public List<BorrowRecord> getUserBorrows(Long userId) {
        User user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));
        return borrowRepository.findByUser(user);
    }
    
    public List<BorrowRecord> getAll() {
        return borrowRepository.findAll();
    }
}
