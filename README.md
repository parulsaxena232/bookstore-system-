# Online Bookstore Management System

A full-stack web application for managing an online bookstore with user authentication, book search, shopping cart, and payment processing.

## Features

- **User Authentication**: Registration and login system with Spring Security
- **Book Management**: Browse, search, and view book details
- **Shopping Cart**: Add books to cart, update quantities, and remove items
- **Order Management**: Create orders from cart and view order history
- **Payment Integration**: Process payments with multiple payment methods
- **Responsive UI**: Modern, mobile-friendly interface with Bootstrap 5

## Technologies

- **Backend**: Java 17, Spring Boot 3.1.5
- **Database**: MySQL
- **Frontend**: Thymeleaf, Bootstrap 5
- **Security**: Spring Security
- **Build Tool**: Maven

## Prerequisites

- Java 17 or higher
- Maven 3.6+
- MySQL 8.0+
- IDE (IntelliJ IDEA, Eclipse, or VS Code)

## Setup Instructions

### 1. Database Setup

1. Install MySQL if not already installed
2. Create a database (or let the application create it automatically):
   ```sql
   CREATE DATABASE bookstore_db;
   ```
3. Update database credentials in `src/main/resources/application.properties`:
   ```properties
   spring.datasource.username=root
   spring.datasource.password=your_password
   ```

### 2. Build and Run

1. Clone or download the project
2. Navigate to the project directory
3. Build the project:
   ```bash
   mvn clean install
   ```
4. Run the application:
   ```bash
   mvn spring-boot:run
   ```
   Or run the `BookstoreApplication` class from your IDE

### 3. Access the Application

- Open your browser and navigate to: `http://localhost:8080`
- The application will automatically create database tables and populate sample books

## Usage

1. **Register a New Account**: Click "Register" and fill in your details
2. **Login**: Use your credentials to login
3. **Browse Books**: View available books on the home page
4. **Search Books**: Use the search bar to find books by title, author, category, or ISBN
5. **Add to Cart**: Click "Add to Cart" on any book
6. **View Cart**: Click "Cart" in the navigation to view and manage cart items
7. **Checkout**: Click "Checkout" to create an order
8. **Payment**: Complete payment with your preferred payment method
9. **View Orders**: Check "My Orders" to see your order history

## Project Structure

```
bookstore/
├── src/
│   ├── main/
│   │   ├── java/com/bookstore/
│   │   │   ├── config/          # Security and configuration
│   │   │   ├── controller/      # REST controllers
│   │   │   ├── dto/             # Data Transfer Objects
│   │   │   ├── entity/          # JPA entities
│   │   │   ├── repository/      # Data access layer
│   │   │   └── service/         # Business logic
│   │   └── resources/
│   │       ├── static/css/      # CSS files
│   │       ├── templates/       # Thymeleaf templates
│   │       └── application.properties
│   └── test/
└── pom.xml
```

## Database Schema

- **users**: User accounts and authentication
- **books**: Book catalog
- **cart_items**: Shopping cart items
- **orders**: Customer orders
- **order_items**: Items in each order
- **payments**: Payment transactions

## Default Sample Data

The application automatically creates sample books on first run:
- The Great Gatsby
- To Kill a Mockingbird
- 1984
- Pride and Prejudice
- The Catcher in the Rye
- Clean Code

## Security Notes

- Passwords are encrypted using BCrypt
- CSRF protection is disabled for development (enable in production)
- User roles: ROLE_USER (default), ROLE_ADMIN (for admin features)

## Future Enhancements

- Admin panel for book management
- Book reviews and ratings
- Email notifications
- Advanced payment gateway integration (Stripe, PayPal)
- Book recommendations
- Wishlist functionality
- Order tracking

## License

This project is open source and available for educational purposes.

## Support

For issues or questions, please create an issue in the project repository.

