# Bugs Fixed and Required Extensions

## ✅ Bugs Fixed

### 1. **CartItem.java** - Missing Import
- **Issue**: Missing `BigDecimal` import
- **Fix**: Added `import java.math.BigDecimal;`
- **Location**: `src/main/java/com/bookstore/entity/CartItem.java`

### 2. **CartItem.java** - Null Pointer Exception Prevention
- **Issue**: `getSubtotal()` method could throw NPE if book or price is null
- **Fix**: Added null checks before calculation
- **Location**: `src/main/java/com/bookstore/entity/CartItem.java`

### 3. **OrderItem.java** - Null Pointer Exception Prevention
- **Issue**: `getSubtotal()` method could throw NPE if price or quantity is null
- **Fix**: Added null checks before calculation
- **Location**: `src/main/java/com/bookstore/entity/OrderItem.java`

### 4. **CartService.java** - Null Pointer Exception Prevention
- **Issue**: `convertToDto()` method could throw NPE if book is null
- **Fix**: Added null check before accessing book properties
- **Location**: `src/main/java/com/bookstore/service/CartService.java`

### 5. **CartItemRepository.java** - Import Issue
- **Issue**: Used fully qualified class name instead of import
- **Fix**: Added proper import for `Book` entity
- **Location**: `src/main/java/com/bookstore/repository/CartItemRepository.java`

### 6. **PaymentService.java** - Bidirectional Relationship Fix
- **Issue**: Incorrect handling of Order-Payment relationship
- **Fix**: Fixed the relationship setup and saving logic
- **Location**: `src/main/java/com/bookstore/service/PaymentService.java`

### 7. **Order.java** - Cascade Configuration
- **Issue**: Incorrect cascade configuration for Payment relationship
- **Fix**: Removed cascade from inverse side (Payment is owning side)
- **Location**: `src/main/java/com/bookstore/entity/Order.java`

## 📦 Required Extensions/Software

### For VS Code / Cursor:

1. **Extension Pack for Java** (Microsoft)
   - Extension ID: `vscjava.vscode-java-pack`
   - Includes:
     - Language Support for Java
     - Debugger for Java
     - Test Runner for Java
     - Maven for Java
     - Project Manager for Java

2. **Spring Boot Extension Pack** (VMware)
   - Extension ID: `vmware.vscode-boot-dev-pack`
   - Includes Spring Boot tools and support

3. **Thymeleaf** (if available)
   - For Thymeleaf template syntax highlighting

### Required Software:

1. **Java Development Kit (JDK) 17 or higher**
   - Download from: https://adoptium.net/ or https://www.oracle.com/java/technologies/downloads/
   - Verify installation: `java -version`

2. **Apache Maven 3.6+**
   - Download from: https://maven.apache.org/download.cgi
   - Add to PATH environment variable
   - Verify installation: `mvn -version`

3. **MySQL 8.0+**
   - Download from: https://dev.mysql.com/downloads/mysql/
   - Or use MySQL Workbench: https://dev.mysql.com/downloads/workbench/
   - Default port: 3306

4. **Git** (Optional but recommended)
   - Download from: https://git-scm.com/downloads

### IDE Setup (Alternative to VS Code):

**IntelliJ IDEA** (Recommended for Spring Boot):
- Community Edition (Free): https://www.jetbrains.com/idea/download/
- Includes built-in Maven, Spring Boot support, and database tools

**Eclipse IDE for Enterprise Java and Web Developers**:
- Download from: https://www.eclipse.org/downloads/
- Install Spring Tools 4 plugin

## 🔧 Configuration Steps

### 1. Database Setup
1. Install MySQL
2. Start MySQL service
3. Update `src/main/resources/application.properties`:
   ```properties
   spring.datasource.username=your_username
   spring.datasource.password=your_password
   ```

### 2. Build and Run
```bash
# Navigate to project directory
cd bookstore

# Build the project
mvn clean install

# Run the application
mvn spring-boot:run
```

### 3. Access Application
- Open browser: http://localhost:8080
- The application will auto-create database tables on first run

## ⚠️ Important Notes

1. **Lombok**: If using an IDE, ensure Lombok plugin is installed and annotation processing is enabled
2. **MySQL**: Make sure MySQL service is running before starting the application
3. **Port 8080**: Ensure port 8080 is not in use by another application
4. **Java Version**: Must be Java 17 or higher (Spring Boot 3.x requirement)

## 🐛 Common Issues and Solutions

### Issue: "Maven not found"
**Solution**: Install Maven and add to PATH, or use IDE's built-in Maven

### Issue: "MySQL connection refused"
**Solution**: 
- Check MySQL service is running
- Verify username/password in application.properties
- Check MySQL port (default 3306)

### Issue: "Port 8080 already in use"
**Solution**: 
- Change port in `application.properties`: `server.port=8081`
- Or stop the application using port 8080

### Issue: "Lombok annotations not working"
**Solution**: 
- Install Lombok plugin in IDE
- Enable annotation processing in IDE settings

## ✅ Verification Checklist

- [ ] Java 17+ installed and configured
- [ ] Maven installed and in PATH
- [ ] MySQL installed and running
- [ ] Database credentials updated in application.properties
- [ ] VS Code/IDE extensions installed
- [ ] Project builds successfully (`mvn clean install`)
- [ ] Application starts without errors
- [ ] Can access http://localhost:8080

## 📝 Next Steps

1. Run the application
2. Register a new user account
3. Browse books and add to cart
4. Complete a test order
5. Verify all features work correctly

