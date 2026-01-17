# Frontend Troubleshooting Guide

## Common Issues and Solutions

### Issue 1: Blank Page or "Whitelabel Error Page"

**Symptoms:**
- Page shows blank or Spring Boot error page
- No content displayed

**Solutions:**

1. **Check if application is running:**
   ```bash
   # Check if server is running on port 8080
   # Open browser and go to: http://localhost:8080
   ```

2. **Check database connection:**
   - Ensure MySQL is running
   - Verify credentials in `application.properties`
   - Check console for database connection errors

3. **Check if books are initialized:**
   - Look for "Sample books initialized!" message in console
   - If not, the DataInitializer might not be running
   - Try restarting the application

4. **Clear browser cache:**
   - Press `Ctrl + F5` to hard refresh
   - Or clear browser cache completely

### Issue 2: CSS/JavaScript Not Loading

**Symptoms:**
- Page loads but no styling
- Bootstrap components not working

**Solutions:**

1. **Check static resources:**
   - Verify `src/main/resources/static/css/style.css` exists
   - Check browser console (F12) for 404 errors

2. **Check security configuration:**
   - Static resources should be permitted in SecurityConfig
   - Paths like `/css/**`, `/js/**`, `/images/**` should be allowed

3. **Check Thymeleaf template:**
   - Ensure `th:href="@{/css/style.css}"` is used (not regular href)
   - Check for proper Thymeleaf namespace

### Issue 3: Template Not Found Error

**Symptoms:**
- Error: "Template not found"
- 404 error for template files

**Solutions:**

1. **Check template location:**
   - Templates should be in `src/main/resources/templates/`
   - File names should match controller return values (e.g., "books" → "books.html")

2. **Check Thymeleaf configuration:**
   - Verify `application.properties` has correct Thymeleaf settings
   - `spring.thymeleaf.prefix=classpath:/templates/`
   - `spring.thymeleaf.suffix=.html`

3. **Check template syntax:**
   - Ensure proper Thymeleaf namespace: `xmlns:th="http://www.thymeleaf.org"`
   - Check for syntax errors in templates

### Issue 4: Navigation Not Working

**Symptoms:**
- Links don't work
- Navigation bar not showing

**Solutions:**

1. **Check fragment inclusion:**
   - Verify `th:replace="~{fragments/navbar :: navbar}"` syntax
   - Ensure `fragments/navbar.html` exists

2. **Check security configuration:**
   - Routes like `/books`, `/login`, `/register` should be permitted
   - Authenticated routes need login

### Issue 5: Books Not Displaying

**Symptoms:**
- Page loads but no books shown
- "No books found" message

**Solutions:**

1. **Check database:**
   - Verify books table exists
   - Check if sample books were inserted
   - Run SQL query: `SELECT * FROM books;`

2. **Check DataInitializer:**
   - Look for initialization messages in console
   - Verify `@Component` annotation is present
   - Check if `bookRepository.count() == 0` condition is met

3. **Manually add books:**
   - If initialization failed, manually insert books via SQL or application

## Step-by-Step Debugging

### Step 1: Verify Application Starts
```bash
# Run the application
mvn spring-boot:run

# Look for these messages:
# - "Started BookstoreApplication"
# - "Sample books initialized!"
# - No error messages
```

### Step 2: Check Browser Console
1. Open browser (Chrome/Firefox)
2. Press `F12` to open Developer Tools
3. Go to Console tab
4. Look for JavaScript errors
5. Go to Network tab
6. Refresh page and check for failed requests (red entries)

### Step 3: Check Server Logs
Look for:
- Database connection errors
- Template rendering errors
- Security authentication errors
- Hibernate/JPA errors

### Step 4: Test Direct URLs
Try accessing these URLs directly:
- http://localhost:8080/books
- http://localhost:8080/login
- http://localhost:8080/register
- http://localhost:8080/css/style.css (should show CSS content)

### Step 5: Verify Database
```sql
-- Connect to MySQL
mysql -u root -p

-- Use database
USE bookstore_db;

-- Check tables
SHOW TABLES;

-- Check books
SELECT COUNT(*) FROM books;
SELECT * FROM books LIMIT 5;
```

## Quick Fixes

### Fix 1: Restart Application
```bash
# Stop the application (Ctrl+C)
# Then restart
mvn spring-boot:run
```

### Fix 2: Rebuild Project
```bash
# Clean and rebuild
mvn clean install
mvn spring-boot:run
```

### Fix 3: Clear Database and Restart
```sql
-- Drop and recreate database
DROP DATABASE bookstore_db;
CREATE DATABASE bookstore_db;
```
Then restart application (it will recreate tables and add sample data)

### Fix 4: Check Port Conflicts
```bash
# Windows: Check if port 8080 is in use
netstat -ano | findstr :8080

# If port is in use, change port in application.properties:
# server.port=8081
```

## Expected Behavior

### When Application Starts Successfully:
1. Console shows: "Started BookstoreApplication"
2. Console shows: "Sample books initialized!"
3. Browser at http://localhost:8080 redirects to /books
4. Books page shows 6 sample books
5. Navigation bar is visible
6. CSS styling is applied
7. Bootstrap components work (dropdowns, modals, etc.)

### When Everything Works:
- ✅ Homepage redirects to /books
- ✅ Books are displayed in cards
- ✅ Search functionality works
- ✅ Login/Register pages load
- ✅ Navigation bar shows correct links
- ✅ CSS styling is applied
- ✅ No console errors in browser

## Still Having Issues?

1. **Check application logs** for specific error messages
2. **Verify Java version**: `java -version` (should be 17+)
3. **Verify Maven version**: `mvn -version`
4. **Check MySQL is running**: `mysql --version`
5. **Verify all dependencies** are downloaded: `mvn dependency:resolve`

## Contact/Support

If issues persist:
1. Share the exact error message from console
2. Share browser console errors (F12)
3. Share application startup logs
4. Verify all prerequisites are installed

