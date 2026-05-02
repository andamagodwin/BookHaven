# BookHaven - Mobile Application Development Coursework

## Task 1: Requirements Analysis (10 Marks)

### 1.1 Purpose of the Application

BookHaven is a mobile application designed for a small retail bookshop to digitize its product and order management processes. The application replaces the manual notebook-based system previously used to record customer orders and track book inventory. It enables staff to manage the book catalog, register customers, create orders, and track order status from a smartphone, reducing errors, preventing lost records, and improving sales tracking efficiency.

### 1.2 Functional Requirements

| # | Functional Requirement | Description |
|---|------------------------|-------------|
| FR1 | User Authentication | The system shall authenticate employees using username and password credentials, with role-based access (admin/employee). |
| FR2 | Product Management | Admin users shall be able to add, edit, and delete books from the catalog, including details such as title, author, ISBN, price, quantity, and category. |
| FR3 | Product Viewing | All authenticated users shall be able to view the complete list of books in the catalog with their details and stock levels. |
| FR4 | Customer Order Creation | Users shall be able to create customer orders by selecting a customer, choosing a book, specifying quantity, and the system shall calculate the total price automatically. |
| FR5 | Order History & Status Management | Users shall be able to view all past orders and update their status (Pending, Completed, Cancelled). |

### 1.3 Non-Functional Requirements

| # | Non-Functional Requirement | Description |
|---|----------------------------|-------------|
| NFR1 | Usability | The application shall have an intuitive card-based interface that employees can learn to use within 10 minutes without formal training. |
| NFR2 | Performance | All database operations (insert, update, delete, query) shall complete within 2 seconds on devices running Android 7.0 (API 24) or higher. |
| NFR3 | Data Integrity | The application shall enforce referential integrity between orders, customers, and books using foreign key constraints, preventing orphaned records. |

### 1.4 Use Case Diagram

```
┌─────────────────────────────────────────────────────────────┐
│                      BookHaven System                         │
│                                                              │
│  ┌──────────────┐     ┌──────────────────┐                  │
│  │              │     │                  │                   │
│  │   Login      │     │  View Book       │                  │
│  │              │     │  Catalog         │                   │
│  └──────┬───────┘     └────────┬─────────┘                  │
│         │                      │                             │
│         │    ┌─────────────────┤                             │
│         │    │                 │                              │
│  ┌──────┴────┴──┐    ┌────────┴─────────┐                   │
│  │              │    │                  │                    │
│  │  Create      │    │  View Order      │                   │
│  │  Order       │    │  History         │                   │
│  │              │    │                  │                    │
│  └──────────────┘    └──────────────────┘                   │
│                                                              │
│  ┌──────────────┐    ┌──────────────────┐                   │
│  │              │    │                  │                    │
│  │  Add/Edit    │    │  Delete          │                   │
│  │  Book        │    │  Book            │                   │
│  │              │    │                  │                    │
│  └──────────────┘    └──────────────────┘                   │
│                                                              │
│  ┌──────────────┐    ┌──────────────────┐                   │
│  │              │    │                  │                    │
│  │  Add         │    │  Update Order    │                   │
│  │  Customer    │    │  Status          │                   │
│  │              │    │                  │                    │
│  └──────────────┘    └──────────────────┘                   │
│                                                              │
└─────────────────────────────────────────────────────────────┘

         ┌───────┐                    ┌───────────┐
         │       │                    │           │
         │ Admin │────────────────────│ Employee  │
         │       │                    │           │
         └───────┘                    └───────────┘

Actor Relationships:
─────────────────────
Admin can:        Login, View Catalog, Add/Edit/Delete Book,
                  Create Order, Add Customer, View Order History,
                  Update Order Status

Employee can:     Login, View Catalog, Create Order,
                  Add Customer, View Order History,
                  Update Order Status
```

---

## Task 2: System Design (20 Marks)

### 2.1 User Interface Design

#### Screen 1: Login Screen
```
┌──────────────────────────────┐
│                              │
│         BookHaven            │
│  Sign in with your staff     │
│       credentials            │
│                              │
│  ┌────────────────────────┐  │
│  │ Username               │  │
│  └────────────────────────┘  │
│                              │
│  ┌────────────────────────┐  │
│  │ Password          👁   │  │
│  └────────────────────────┘  │
│                              │
│  Invalid credentials         │
│                              │
│  ┌────────────────────────┐  │
│  │       SIGN IN          │  │
│  └────────────────────────┘  │
│                              │
└──────────────────────────────┘
```

#### Screen 2: Dashboard Screen
```
┌──────────────────────────────┐
│                              │
│  Welcome, admin              │
│  Admin                       │
│                              │
│  ┌────────────────────────┐  │
│  │ 📚 Book Catalog        │  │
│  │    View, add, edit and  │  │
│  │    remove books         │  │
│  └────────────────────────┘  │
│                              │
│  ┌────────────────────────┐  │
│  │ 🛒 New Order           │  │
│  │    Create a customer    │  │
│  │    order                │  │
│  └────────────────────────┘  │
│                              │
│  ┌────────────────────────┐  │
│  │ 📋 Order History       │  │
│  │    View and manage all  │  │
│  │    orders               │  │
│  └────────────────────────┘  │
│                              │
│  ┌────────────────────────┐  │
│  │       LOGOUT           │  │
│  └────────────────────────┘  │
│                              │
└──────────────────────────────┘
```

#### Screen 3: Product List Screen (Book Catalog)
```
┌──────────────────────────────┐
│  Book Catalog                │
│                              │
│  ┌────────────────────────┐  │
│  │ Things Fall Apart       │  │
│  │ by Chinua Achebe        │  │
│  │ Fiction    Stock: 15    │  │
│  │              UGX 45,000 │  │
│  │            [✏️] [🗑️]    │  │
│  └────────────────────────┘  │
│                              │
│  ┌────────────────────────┐  │
│  │ Clean Code              │  │
│  │ by Robert C. Martin     │  │
│  │ Technology Stock: 8     │  │
│  │              UGX 85,000 │  │
│  │            [✏️] [🗑️]    │  │
│  └────────────────────────┘  │
│                              │
│  ┌────────────────────────┐  │
│  │ Half of a Yellow Sun    │  │
│  │ by Chimamanda Adichie   │  │
│  │ Fiction    Stock: 12    │  │
│  │              UGX 50,000 │  │
│  │            [✏️] [🗑️]    │  │
│  └────────────────────────┘  │
│                          [+] │
└──────────────────────────────┘
```

#### Screen 4: Add Product Screen
```
┌──────────────────────────────┐
│  Add Book                    │
│                              │
│  ┌────────────────────────┐  │
│  │ Book Title              │  │
│  └────────────────────────┘  │
│                              │
│  ┌────────────────────────┐  │
│  │ Author                  │  │
│  └────────────────────────┘  │
│                              │
│  ┌────────────────────────┐  │
│  │ ISBN                    │  │
│  └────────────────────────┘  │
│                              │
│  ┌────────────────────────┐  │
│  │ Price (UGX)             │  │
│  └────────────────────────┘  │
│                              │
│  ┌────────────────────────┐  │
│  │ Stock Quantity          │  │
│  └────────────────────────┘  │
│                              │
│  ┌────────────────────────┐  │
│  │ Category                │  │
│  └────────────────────────┘  │
│                              │
│  ┌────────────────────────┐  │
│  │      SAVE BOOK         │  │
│  └────────────────────────┘  │
│                              │
└──────────────────────────────┘
```

#### Screen 5: Customer Order Screen
```
┌──────────────────────────────┐
│  Create Order                │
│                              │
│  ┌─ Add New Customer ─────┐  │
│  │                        │  │
│  │ [Customer Name       ] │  │
│  │ [Phone Number        ] │  │
│  │ [Email               ] │  │
│  │ [Address             ] │  │
│  │                        │  │
│  │ [ADD CUSTOMER]         │  │
│  └────────────────────────┘  │
│                              │
│  ┌─ Order Details ────────┐  │
│  │                        │  │
│  │ Select Customer        │  │
│  │ [-- Select Customer --]│  │
│  │                        │  │
│  │ Select Book            │  │
│  │ [-- Select Book --   ] │  │
│  │                        │  │
│  │ [Quantity: 1         ] │  │
│  │                        │  │
│  │ Total: UGX 45,000      │  │
│  │                        │  │
│  │ [    PLACE ORDER     ] │  │
│  └────────────────────────┘  │
│                              │
└──────────────────────────────┘
```

### 2.2 Navigation Flow Diagram

```
┌──────────────┐
│              │
│    Login     │
│    Screen    │
│              │
└──────┬───────┘
       │ (successful login)
       ▼
┌──────────────┐
│              │
│  Dashboard   │◄──────────────────────────────┐
│              │                               │
└──┬───┬───┬───┘                               │
   │   │   │                                   │
   │   │   └──────────────┐                    │
   │   │                  │                    │
   ▼   ▼                  ▼                    │
┌──────────┐  ┌───────────────┐  ┌───────────────┐
│ Product  │  │   Customer    │  │    Order      │
│  List    │  │    Order      │  │   History     │
│          │  │               │  │               │
└────┬─────┘  └───────────────┘  └───────────────┘
     │
     │ (FAB click - admin only)
     ▼
┌──────────┐
│ Add/Edit │
│  Product │
│          │
└──────────┘

Navigation Method: Explicit Intents with putExtra() for data passing
Back Navigation: Android system back button returns to previous Activity
Logout: Clears Activity stack and returns to Login Screen
```

### 2.3 Database Schema

#### Users Table
| Column    | Data Type | Constraints        | Description              |
|-----------|-----------|--------------------|--------------------------|
| username  | TEXT      | PRIMARY KEY        | Unique login identifier  |
| password  | TEXT      | NOT NULL           | User password            |
| user_type | TEXT      | NOT NULL           | Role: "admin"/"employee" |

#### Books Table (Product Table)
| Column   | Data Type | Constraints              | Description              |
|----------|-----------|--------------------------|--------------------------|
| id       | INTEGER   | PRIMARY KEY AUTOINCREMENT| Unique book identifier   |
| title    | TEXT      | NOT NULL                 | Book title               |
| author   | TEXT      | NOT NULL                 | Author name              |
| isbn     | TEXT      |                          | ISBN number              |
| price    | REAL      | NOT NULL                 | Price in UGX             |
| quantity | INTEGER   | NOT NULL DEFAULT 0       | Stock quantity           |
| category | TEXT      |                          | Book category/genre      |

#### Customers Table
| Column  | Data Type | Constraints              | Description              |
|---------|-----------|--------------------------|--------------------------|
| id      | INTEGER   | PRIMARY KEY AUTOINCREMENT| Unique customer ID       |
| name    | TEXT      | NOT NULL                 | Full name                |
| phone   | TEXT      |                          | Phone number             |
| email   | TEXT      |                          | Email address            |
| address | TEXT      |                          | Physical address         |

#### Orders Table
| Column      | Data Type | Constraints              | Description              |
|-------------|-----------|--------------------------|--------------------------|
| id          | INTEGER   | PRIMARY KEY AUTOINCREMENT| Unique order ID          |
| customer_id | INTEGER   | NOT NULL, FOREIGN KEY    | References customers(id) |
| book_id     | INTEGER   | NOT NULL, FOREIGN KEY    | References books(id)     |
| quantity    | INTEGER   | NOT NULL                 | Number of books ordered  |
| total_price | REAL      | NOT NULL                 | Calculated total         |
| status      | TEXT      | NOT NULL DEFAULT 'Pending'| Order status            |
| order_date  | TEXT      | NOT NULL                 | Timestamp of creation    |

#### Entity Relationship Diagram
```
┌──────────────┐         ┌──────────────┐
│   CUSTOMERS  │         │    BOOKS     │
├──────────────┤         ├──────────────┤
│ *id (PK)     │         │ *id (PK)     │
│  name        │         │  title       │
│  phone       │         │  author      │
│  email       │         │  isbn        │
│  address     │         │  price       │
│              │         │  quantity    │
│              │         │  category    │
└──────┬───────┘         └──────┬───────┘
       │                        │
       │ 1                    1 │
       │                        │
       │ ┌──────────────┐       │
       └─┤   ORDERS     ├───────┘
       * ├──────────────┤ *
         │ *id (PK)     │
         │  customer_id │──── FK → CUSTOMERS(id)
         │  book_id     │──── FK → BOOKS(id)
         │  quantity    │
         │  total_price │
         │  status      │
         │  order_date  │
         └──────────────┘

Relationships:
• One Customer can have Many Orders (1:M)
• One Book can appear in Many Orders (1:M)
```

---

## Task 3: Mobile Application Development (30 Marks)

### 3.1 Project Structure

```
BookHaven/
├── app/src/main/java/com/example/bookhaven/
│   ├── activities/
│   │   ├── LoginActivity.java          (User authentication)
│   │   ├── DashboardActivity.java      (Main navigation hub)
│   │   ├── ProductListActivity.java    (Book catalog display)
│   │   ├── AddProductActivity.java     (Add/Edit books)
│   │   ├── CustomerOrderActivity.java  (Create orders)
│   │   └── OrderHistoryActivity.java   (View order history)
│   ├── adapters/
│   │   ├── BookAdapter.java            (RecyclerView adapter for books)
│   │   └── OrderAdapter.java           (RecyclerView adapter for orders)
│   ├── database/
│   │   └── DatabaseHelper.java         (SQLite database operations)
│   └── models/
│       ├── Book.java                   (Book data model)
│       ├── Customer.java               (Customer data model)
│       └── Order.java                  (Order data model)
├── app/src/main/res/layout/
│   ├── activity_login.xml
│   ├── activity_dashboard.xml
│   ├── activity_product_list.xml
│   ├── activity_add_product.xml
│   ├── activity_customer_order.xml
│   ├── activity_order_history.xml
│   ├── item_book.xml
│   └── item_order.xml
└── app/src/main/res/values/
    ├── colors.xml
    ├── strings.xml
    └── themes.xml
```

### 3.2 Sample Code: Activity Creation (LoginActivity.java)

```java
package com.example.bookhaven.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.bookhaven.R;
import com.example.bookhaven.database.DatabaseHelper;

public class LoginActivity extends AppCompatActivity {

    private EditText etUsername, etPassword;
    private Button btnLogin;
    private TextView tvError;
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        dbHelper = DatabaseHelper.getInstance(this);

        etUsername = findViewById(R.id.etUsername);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);
        tvError = findViewById(R.id.tvError);

        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                handleLogin();
            }
        });
    }

    private void handleLogin() {
        String username = etUsername.getText().toString().trim();
        String password = etPassword.getText().toString().trim();

        if (username.isEmpty() || password.isEmpty()) {
            tvError.setText("Please enter both username and password");
            tvError.setVisibility(View.VISIBLE);
            return;
        }

        String userType = dbHelper.authenticateUser(username, password);

        if (userType != null) {
            // Navigate to Dashboard using Intent
            Intent intent = new Intent(LoginActivity.this, DashboardActivity.class);
            intent.putExtra("USER_TYPE", userType);
            intent.putExtra("USERNAME", username);
            startActivity(intent);
            finish();
        } else {
            tvError.setText("Invalid username or password");
            tvError.setVisibility(View.VISIBLE);
        }
    }
}
```

### 3.3 Sample Code: Database Operations (DatabaseHelper.java)

```java
package com.example.bookhaven.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.example.bookhaven.models.Book;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "bookhaven.db";
    private static final int DATABASE_VERSION = 1;

    // --- INSERT Operation ---
    public long insertBook(Book book) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("title", book.getTitle());
        values.put("author", book.getAuthor());
        values.put("isbn", book.getIsbn());
        values.put("price", book.getPrice());
        values.put("quantity", book.getQuantity());
        values.put("category", book.getCategory());
        return db.insert("books", null, values);
    }

    // --- UPDATE Operation ---
    public int updateBook(Book book) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("title", book.getTitle());
        values.put("author", book.getAuthor());
        values.put("isbn", book.getIsbn());
        values.put("price", book.getPrice());
        values.put("quantity", book.getQuantity());
        values.put("category", book.getCategory());
        return db.update("books", values, "id=?",
                new String[]{String.valueOf(book.getId())});
    }

    // --- DELETE Operation ---
    public int deleteBook(int bookId) {
        SQLiteDatabase db = this.getWritableDatabase();
        return db.delete("books", "id=?",
                new String[]{String.valueOf(bookId)});
    }

    // --- READ Operation ---
    public List<Book> getAllBooks() {
        List<Book> books = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query("books", null, null, null,
                null, null, "title ASC");
        if (cursor.moveToFirst()) {
            do {
                Book book = new Book();
                book.setId(cursor.getInt(cursor.getColumnIndexOrThrow("id")));
                book.setTitle(cursor.getString(cursor.getColumnIndexOrThrow("title")));
                book.setAuthor(cursor.getString(cursor.getColumnIndexOrThrow("author")));
                book.setPrice(cursor.getDouble(cursor.getColumnIndexOrThrow("price")));
                book.setQuantity(cursor.getInt(cursor.getColumnIndexOrThrow("quantity")));
                books.add(book);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return books;
    }
}
```

### 3.4 Sample Code: Event Handling (Button Clicks)

```java
// In DashboardActivity.java - Navigation using Intents

CardView cardProducts = findViewById(R.id.cardProducts);
CardView cardNewOrder = findViewById(R.id.cardNewOrder);
CardView cardOrderHistory = findViewById(R.id.cardOrderHistory);
CardView cardLogout = findViewById(R.id.cardLogout);

// Navigate to Product List
cardProducts.setOnClickListener(new View.OnClickListener() {
    @Override
    public void onClick(View v) {
        Intent intent = new Intent(DashboardActivity.this, ProductListActivity.class);
        intent.putExtra("USER_TYPE", userType);
        startActivity(intent);
    }
});

// Navigate to New Order
cardNewOrder.setOnClickListener(new View.OnClickListener() {
    @Override
    public void onClick(View v) {
        Intent intent = new Intent(DashboardActivity.this, CustomerOrderActivity.class);
        startActivity(intent);
    }
});

// Logout - Clear activity stack
cardLogout.setOnClickListener(new View.OnClickListener() {
    @Override
    public void onClick(View v) {
        Intent intent = new Intent(DashboardActivity.this, LoginActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }
});
```

### 3.5 Sample Code: Intent for Screen Navigation

```java
// Passing data between activities using Intent extras

// Sending data (from ProductListActivity to AddProductActivity)
Intent intent = new Intent(ProductListActivity.this, AddProductActivity.class);
intent.putExtra("USER_TYPE", userType);
intent.putExtra("BOOK_ID", book.getId());  // Pass book ID for editing
startActivity(intent);

// Receiving data (in AddProductActivity)
String userType = getIntent().getStringExtra("USER_TYPE");
int bookId = getIntent().getIntExtra("BOOK_ID", -1);

if (bookId != -1) {
    // Editing mode - load existing book data
    loadBookData();
} else {
    // Adding mode - empty form
}
```

---

## Task 4: Testing and Evaluation (10 Marks)

### 4.1 Functional Testing

The following test cases were performed on the BookHaven application to verify correct functionality:

| Test # | Test Description | Input | Expected Output | Actual Output | Status |
|--------|-----------------|-------|-----------------|---------------|--------|
| TC01 | Login with valid admin credentials | Username: "admin", Password: "admin123" | Navigate to Dashboard, display "Welcome, admin" with role "Admin" | Dashboard displayed with "Welcome, admin" and role "Admin" | ✅ PASS |
| TC02 | Login with invalid credentials | Username: "admin", Password: "wrongpass" | Error message "Invalid username or password" displayed, remain on login screen | Error message displayed correctly, user stays on login screen | ✅ PASS |
| TC03 | Add a new book to catalog | Title: "The Alchemist", Author: "Paulo Coelho", Price: 35000, Qty: 20, Category: "Fiction" | Book saved to database, toast "Book added successfully", return to catalog showing new book | Book appears in catalog with correct details, success toast shown | ✅ PASS |
| TC04 | Create order with insufficient stock | Select customer, select book with stock=5, enter quantity=10 | Error message "Not enough stock available", order not created | Toast "Not enough stock available" shown, order not placed | ✅ PASS |
| TC05 | Create order with valid data | Customer: "John Doe", Book: "The Alchemist" (UGX 35,000), Quantity: 2 | Order created with total UGX 70,000, status "Pending", book stock reduced by 2 | Order created successfully, total shows UGX 70,000, book stock reduced from 20 to 18 | ✅ PASS |
| TC06 | Employee cannot see edit/delete buttons | Login as employee, navigate to Book Catalog | Edit and Delete buttons hidden, FAB hidden | Edit/Delete buttons not visible, FAB not displayed for employee role | ✅ PASS |
| TC07 | Update order status to Completed | Click "Complete" button on a Pending order | Order status changes to "Completed", Complete/Cancel buttons disappear | Status updated to "Completed" in green, action buttons hidden | ✅ PASS |
| TC08 | Add book with empty required fields | Title: "", Author: "", Price: "" | Toast error "Title, Author, and Price are required", book not saved | Toast displayed with validation message, form stays open | ✅ PASS |

### 4.2 Test Summary

- **Total Test Cases**: 8
- **Passed**: 8
- **Failed**: 0
- **Test Coverage Areas**: Authentication, Product CRUD, Order Creation, Input Validation, Role-Based Access, Status Management

### 4.3 Evaluation

**Strengths:**
- The application successfully digitizes the manual order recording process
- Role-based access control prevents unauthorized product modifications
- Input validation prevents invalid data from entering the database
- Stock management automatically reduces inventory when orders are placed

**Limitations:**
- No network connectivity required (fully offline with SQLite)
- Password storage is in plain text (would need hashing for production)
- No search or filter functionality for large catalogs

**Future Improvements:**
- Implement Firebase for cloud-based data synchronization
- Add barcode scanning for ISBN entry
- Generate sales reports and analytics
- Add password encryption using BCrypt
