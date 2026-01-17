# Quick Start Guide - Frontend Display

## Steps to Show Your Frontend

### 1. Start the Application
```bash
# Navigate to project directory
cd bookstore

# Run the application
mvn spring-boot:run
```

**Wait for these messages:**
- ✅ "Started BookstoreApplication"
- ✅ "Sample books initialized!"

### 2. Open Browser
Open your web browser and go to:
```
http://localhost:8080
```

This will automatically redirect to:
```
http://localhost:8080/books
```

### 3. What You Should See

**Expected Display:**
- 📚 Navigation bar at the top (blue background)
- "Browse Books" heading
- Search bar on the right
- 6 book cards displayed in a grid:
  - The Great Gatsby
  - To Kill a Mockingbird
  - 1984
  - Pride and Prejudice
  - The Catcher in the Rye
  - Clean Code

### 4. If You See a Blank Page

**Check these:**

1. **Is the application running?**
   - Look at the console/terminal
   - Should see "Started BookstoreApplication"
   - If not, check for error messages

2. **Is MySQL running?**
   - Check MySQL service is started
   - Verify connection in `application.properties`

3. **Check browser console:**
   - Press `F12` in browser
   - Look at Console tab for errors
   - Look at Network tab for failed requests

4. **Try direct URL:**
   - http://localhost:8080/books
   - http://localhost:8080/login
   - http://localhost:8080/register

### 5. Common Issues

**Issue: "This site can't be reached"**
- Application is not running
- Start it with `mvn spring-boot:run`

**Issue: Whitelabel Error Page**
- Check console for error messages
- Verify database connection
- Check if port 8080 is available

**Issue: Page loads but no books**
- Check if "Sample books initialized!" appeared in console
- Verify database has books: `SELECT * FROM books;`
- Restart application

**Issue: No styling (plain HTML)**
- Check browser console (F12) for CSS loading errors
- Verify `src/main/resources/static/css/style.css` exists
- Hard refresh: `Ctrl + F5`

### 6. Verify Everything Works

✅ **Navigation:**
- Click "Books" - should show book list
- Click "Login" - should show login page
- Click "Register" - should show registration page

✅ **Books Page:**
- Books displayed in cards
- Search bar works
- "Add to Cart" buttons visible (if logged in)
- "Login to Purchase" buttons visible (if not logged in)

✅ **Styling:**
- Blue navigation bar
- Bootstrap styling applied
- Cards have hover effects
- Responsive layout

### 7. Test Registration and Login

1. Click "Register"
2. Fill in the form:
   - Username: testuser
   - Email: test@example.com
   - Password: password123
   - Full Name: Test User
3. Click "Register"
4. You'll be redirected to login page
5. Login with your credentials
6. You should see your username in the navbar
7. Now you can add books to cart

### 8. Still Not Working?

**Run these checks:**

```bash
# Check Java version (should be 17+)
java -version

# Check Maven version
mvn -version

# Check if port 8080 is in use (Windows)
netstat -ano | findstr :8080
```

**Check application.properties:**
- Database URL is correct
- Username and password are correct
- MySQL is running

**Check console output:**
- Look for any red error messages
- Check if database connection succeeded
- Verify tables were created

## Success Indicators

When everything works, you should see:
- ✅ Application starts without errors
- ✅ "Sample books initialized!" message
- ✅ Browser shows books page with 6 books
- ✅ Navigation bar is visible and functional
- ✅ CSS styling is applied
- ✅ No errors in browser console (F12)

## Need More Help?

See `FRONTEND_TROUBLESHOOTING.md` for detailed troubleshooting steps.

