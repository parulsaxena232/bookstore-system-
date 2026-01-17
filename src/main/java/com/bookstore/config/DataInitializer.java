package com.bookstore.config;

import com.bookstore.entity.Book;
import com.bookstore.entity.User;
import com.bookstore.repository.BookRepository;
import com.bookstore.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        // Initialize Books
        if (bookRepository.count() == 0) {
            // Sample books
            Book book1 = new Book();
            book1.setTitle("The Great Gatsby");
            book1.setAuthor("F. Scott Fitzgerald");
            book1.setIsbn("978-0-7432-7356-5");
            book1.setDescription("A classic American novel set in the Jazz Age, following the mysterious millionaire Jay Gatsby and his obsession with Daisy Buchanan.");
            book1.setPrice(new BigDecimal("12.99"));
            book1.setStockQuantity(50);
            book1.setCategory("Fiction");
            book1.setPublisher("Scribner");
            book1.setPublicationYear(1925);

            Book book2 = new Book();
            book2.setTitle("To Kill a Mockingbird");
            book2.setAuthor("Harper Lee");
            book2.setIsbn("978-0-06-112008-4");
            book2.setDescription("A gripping tale of racial injustice and childhood innocence in the American South.");
            book2.setPrice(new BigDecimal("14.99"));
            book2.setStockQuantity(40);
            book2.setCategory("Fiction");
            book2.setPublisher("HarperCollins");
            book2.setPublicationYear(1960);

            Book book3 = new Book();
            book3.setTitle("1984");
            book3.setAuthor("George Orwell");
            book3.setIsbn("978-0-452-28423-4");
            book3.setDescription("A dystopian social science fiction novel about totalitarian control and surveillance.");
            book3.setPrice(new BigDecimal("13.99"));
            book3.setStockQuantity(60);
            book3.setCategory("Fiction");
            book3.setPublisher("Signet Classic");
            book3.setPublicationYear(1949);

            Book book4 = new Book();
            book4.setTitle("Pride and Prejudice");
            book4.setAuthor("Jane Austen");
            book4.setIsbn("978-0-14-143951-8");
            book4.setDescription("A romantic novel of manners that follows the character development of Elizabeth Bennet.");
            book4.setPrice(new BigDecimal("11.99"));
            book4.setStockQuantity(45);
            book4.setCategory("Fiction");
            book4.setPublisher("Penguin Classics");
            book4.setPublicationYear(1813);

            Book book5 = new Book();
            book5.setTitle("The Catcher in the Rye");
            book5.setAuthor("J.D. Salinger");
            book5.setIsbn("978-0-316-76948-0");
            book5.setDescription("A controversial novel about teenage rebellion and alienation in post-war America.");
            book5.setPrice(new BigDecimal("12.49"));
            book5.setStockQuantity(35);
            book5.setCategory("Fiction");
            book5.setPublisher("Little, Brown and Company");
            book5.setPublicationYear(1951);

            Book book6 = new Book();
            book6.setTitle("Clean Code");
            book6.setAuthor("Robert C. Martin");
            book6.setIsbn("978-0-13-235088-4");
            book6.setDescription("A handbook of agile software craftsmanship with practical advice for writing clean code.");
            book6.setPrice(new BigDecimal("49.99"));
            book6.setStockQuantity(30);
            book6.setCategory("Technology");
            book6.setPublisher("Prentice Hall");
            book6.setPublicationYear(2008);

            bookRepository.save(book1);
            bookRepository.save(book2);
            bookRepository.save(book3);
            bookRepository.save(book4);
            bookRepository.save(book5);
            bookRepository.save(book6);

            System.out.println("Sample books initialized!");
        }

        // Initialize Users
        if (userRepository.count() == 0) {
            // Admin User
            User admin = new User();
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setEmail("admin@bookstore.com");
            admin.setFullName("Admin User");
            admin.setRole("ROLE_ADMIN");
            admin.setAddress("Admin HQ");
            admin.setPhone("1234567890");
            admin.setBalance(new BigDecimal("1000.00"));
            userRepository.save(admin);

            // Regular User
            User user = new User();
            user.setUsername("user");
            user.setPassword(passwordEncoder.encode("user123"));
            user.setEmail("user@bookstore.com");
            user.setFullName("Regular User");
            user.setRole("ROLE_USER");
            user.setAddress("123 User St");
            user.setPhone("0987654321");
            user.setBalance(new BigDecimal("100.00"));
            userRepository.save(user);

            System.out.println("Sample users initialized!");
        }
    }
}
