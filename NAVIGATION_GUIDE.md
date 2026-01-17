# Navigation Guide - All Pages Linked

## Complete Navigation Structure

### Main Navigation (Navbar - Available on All Pages)

**Always Visible:**
- 📚 **Bookstore** (Logo) → Home/Books page
- **Books** → Browse all books

**When Logged In:**
- 🛒 **Cart** → Shopping cart
- 📦 **My Orders** → Order history
- **Username** (displayed)
- **Logout** button

**When Not Logged In:**
- **Login** → Login page
- **Register** → Registration page

## Page-by-Page Navigation

### 1. **Home/Books Page** (`/books`)
**Links From:**
- Navbar: "Bookstore" logo
- Navbar: "Books" link
- Cart page: "Continue Shopping"
- Order history: "Continue Shopping"
- Order details: "Continue Shopping"
- Login page: "Continue as guest"
- Register page: "Browse books without account"

**Links To:**
- Each book card: "Add to Cart" (if logged in)
- Each book card: "Login to Purchase" (if not logged in)
- Search functionality
- Cart (via navbar)
- Login/Register (via navbar)

### 2. **Login Page** (`/login`)
**Links From:**
- Navbar: "Login" link
- Register page: "Login here"
- Books page: "Login to Purchase" button

**Links To:**
- Register page: "Register here"
- Books page: "Continue as guest"
- After successful login: Redirects to Books page

### 3. **Register Page** (`/register`)
**Links From:**
- Navbar: "Register" link
- Login page: "Register here"
- Books page: "Register" button (in empty state)

**Links To:**
- Login page: "Login here"
- Books page: "Browse books without account"
- After successful registration: Redirects to Login page

### 4. **Shopping Cart** (`/cart`)
**Links From:**
- Navbar: "Cart" link (when logged in)
- Books page: "Add to Cart" button
- Payment page: "Back to Cart"

**Links To:**
- Books page: "Continue Shopping"
- Order creation: "Checkout" button → Payment page
- Books page: "Browse books" (when cart is empty)

### 5. **Payment Page** (`/payment/process`)
**Links From:**
- Cart page: "Checkout" button

**Links To:**
- Cart page: "Back to Cart"
- After payment: Redirects to Order Details page

### 6. **Order History** (`/order/history`)
**Links From:**
- Navbar: "My Orders" link (when logged in)

**Links To:**
- Each order: "View Details" → Order Details page
- Books page: "Continue Shopping"

### 7. **Order Details** (`/order/{id}`)
**Links From:**
- Order History: "View Details" button
- Payment page: After successful payment

**Links To:**
- Order History: "Back to Order History"
- Books page: "Continue Shopping"

## Navigation Flow Examples

### Flow 1: Guest User Journey
```
Home → Books → (View Books) → Login → Register → Login → Books → Cart → Checkout → Payment → Order Details
```

### Flow 2: Registered User Journey
```
Login → Books → Add to Cart → Cart → Checkout → Payment → Order Details → Order History → Books
```

### Flow 3: Quick Navigation
```
Any Page → Navbar → Books/Cart/Orders/Login/Register
```

## Quick Access Links

### From Any Page:
- **Home/Books**: Click "Bookstore" logo or "Books" in navbar
- **Cart**: Click "Cart" in navbar (if logged in)
- **Orders**: Click "My Orders" in navbar (if logged in)
- **Login**: Click "Login" in navbar (if not logged in)
- **Register**: Click "Register" in navbar (if not logged in)

### Context-Specific Links:
- **Empty Cart**: "Browse Books" button
- **No Orders**: "Start shopping" link
- **Order Details**: "Back to Order History" button
- **Payment**: "Back to Cart" button
- **Login/Register**: Cross-links between pages

## Breadcrumb Navigation (Implicit)

Users can navigate back using:
1. **Browser Back Button** - Works on all pages
2. **Navbar Links** - Always accessible
3. **Context Buttons** - "Back", "Continue Shopping", etc.
4. **Footer** - Present on all pages

## Mobile Navigation

On mobile devices:
- Navbar collapses into hamburger menu
- All links remain accessible
- Touch-friendly buttons and links
- Responsive design maintained

## Navigation Best Practices Implemented

✅ **Consistent Navbar** - Same on all pages
✅ **Clear Call-to-Actions** - Obvious buttons and links
✅ **Contextual Navigation** - Relevant links on each page
✅ **Breadcrumbs** - Back buttons where needed
✅ **Empty States** - Links to relevant pages
✅ **Error Recovery** - Links to alternative pages
✅ **User Feedback** - Clear navigation paths

## Testing Navigation

### Test Checklist:
- [ ] Can navigate from Books to Cart
- [ ] Can navigate from Cart to Books
- [ ] Can navigate from Login to Register
- [ ] Can navigate from Register to Login
- [ ] Can navigate from Cart to Payment
- [ ] Can navigate from Payment to Cart
- [ ] Can navigate from Orders to Order Details
- [ ] Can navigate from Order Details to Orders
- [ ] Navbar works on all pages
- [ ] All links are clickable
- [ ] Mobile navigation works
- [ ] Browser back button works

## URL Structure

All pages follow consistent URL patterns:
- `/` → Home (redirects to `/books`)
- `/books` → Books listing
- `/login` → Login page
- `/register` → Registration page
- `/cart` → Shopping cart
- `/order/create` → Create order (POST)
- `/order/history` → Order history
- `/order/{id}` → Order details
- `/payment/process` → Payment page

All pages are properly linked and accessible!

