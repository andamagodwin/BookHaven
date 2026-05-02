package com.example.bookhaven.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.example.bookhaven.models.Book;
import com.example.bookhaven.models.Customer;
import com.example.bookhaven.models.Order;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "bookhaven.db";
    private static final int DATABASE_VERSION = 1;

    // Users table
    private static final String TABLE_USERS = "users";
    private static final String COL_USERNAME = "username";
    private static final String COL_PASSWORD = "password";
    private static final String COL_USER_TYPE = "user_type";

    // Books table
    private static final String TABLE_BOOKS = "books";
    private static final String COL_BOOK_ID = "id";
    private static final String COL_TITLE = "title";
    private static final String COL_AUTHOR = "author";
    private static final String COL_ISBN = "isbn";
    private static final String COL_PRICE = "price";
    private static final String COL_QUANTITY = "quantity";
    private static final String COL_CATEGORY = "category";

    // Customers table
    private static final String TABLE_CUSTOMERS = "customers";
    private static final String COL_CUSTOMER_ID = "id";
    private static final String COL_CUSTOMER_NAME = "name";
    private static final String COL_PHONE = "phone";
    private static final String COL_EMAIL = "email";
    private static final String COL_ADDRESS = "address";

    // Orders table
    private static final String TABLE_ORDERS = "orders";
    private static final String COL_ORDER_ID = "id";
    private static final String COL_ORDER_CUSTOMER_ID = "customer_id";
    private static final String COL_ORDER_BOOK_ID = "book_id";
    private static final String COL_ORDER_QUANTITY = "quantity";
    private static final String COL_TOTAL_PRICE = "total_price";
    private static final String COL_STATUS = "status";
    private static final String COL_ORDER_DATE = "order_date";

    private static DatabaseHelper instance;

    public static synchronized DatabaseHelper getInstance(Context context) {
        if (instance == null) {
            instance = new DatabaseHelper(context.getApplicationContext());
        }
        return instance;
    }

    private DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createUsersTable = "CREATE TABLE " + TABLE_USERS + " ("
                + COL_USERNAME + " TEXT PRIMARY KEY, "
                + COL_PASSWORD + " TEXT NOT NULL, "
                + COL_USER_TYPE + " TEXT NOT NULL)";

        String createBooksTable = "CREATE TABLE " + TABLE_BOOKS + " ("
                + COL_BOOK_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COL_TITLE + " TEXT NOT NULL, "
                + COL_AUTHOR + " TEXT NOT NULL, "
                + COL_ISBN + " TEXT, "
                + COL_PRICE + " REAL NOT NULL, "
                + COL_QUANTITY + " INTEGER NOT NULL DEFAULT 0, "
                + COL_CATEGORY + " TEXT)";

        String createCustomersTable = "CREATE TABLE " + TABLE_CUSTOMERS + " ("
                + COL_CUSTOMER_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COL_CUSTOMER_NAME + " TEXT NOT NULL, "
                + COL_PHONE + " TEXT, "
                + COL_EMAIL + " TEXT, "
                + COL_ADDRESS + " TEXT)";

        String createOrdersTable = "CREATE TABLE " + TABLE_ORDERS + " ("
                + COL_ORDER_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COL_ORDER_CUSTOMER_ID + " INTEGER NOT NULL, "
                + COL_ORDER_BOOK_ID + " INTEGER NOT NULL, "
                + COL_ORDER_QUANTITY + " INTEGER NOT NULL, "
                + COL_TOTAL_PRICE + " REAL NOT NULL, "
                + COL_STATUS + " TEXT NOT NULL DEFAULT 'Pending', "
                + COL_ORDER_DATE + " TEXT NOT NULL, "
                + "FOREIGN KEY(" + COL_ORDER_CUSTOMER_ID + ") REFERENCES " + TABLE_CUSTOMERS + "(" + COL_CUSTOMER_ID + "), "
                + "FOREIGN KEY(" + COL_ORDER_BOOK_ID + ") REFERENCES " + TABLE_BOOKS + "(" + COL_BOOK_ID + "))";

        db.execSQL(createUsersTable);
        db.execSQL(createBooksTable);
        db.execSQL(createCustomersTable);
        db.execSQL(createOrdersTable);

        // Insert default users
        ContentValues adminValues = new ContentValues();
        adminValues.put(COL_USERNAME, "admin");
        adminValues.put(COL_PASSWORD, "admin123");
        adminValues.put(COL_USER_TYPE, "admin");
        db.insert(TABLE_USERS, null, adminValues);

        ContentValues employeeValues = new ContentValues();
        employeeValues.put(COL_USERNAME, "employee");
        employeeValues.put(COL_PASSWORD, "employee123");
        employeeValues.put(COL_USER_TYPE, "employee");
        db.insert(TABLE_USERS, null, employeeValues);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_ORDERS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_CUSTOMERS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_BOOKS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USERS);
        onCreate(db);
    }

    // ==================== Authentication ====================

    public String authenticateUser(String username, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_USERS,
                new String[]{COL_USER_TYPE},
                COL_USERNAME + "=? AND " + COL_PASSWORD + "=?",
                new String[]{username, password},
                null, null, null);

        String userType = null;
        if (cursor.moveToFirst()) {
            userType = cursor.getString(0);
        }
        cursor.close();
        return userType;
    }

    // ==================== Book Operations ====================

    public long insertBook(Book book) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_TITLE, book.getTitle());
        values.put(COL_AUTHOR, book.getAuthor());
        values.put(COL_ISBN, book.getIsbn());
        values.put(COL_PRICE, book.getPrice());
        values.put(COL_QUANTITY, book.getQuantity());
        values.put(COL_CATEGORY, book.getCategory());
        return db.insert(TABLE_BOOKS, null, values);
    }

    public int updateBook(Book book) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_TITLE, book.getTitle());
        values.put(COL_AUTHOR, book.getAuthor());
        values.put(COL_ISBN, book.getIsbn());
        values.put(COL_PRICE, book.getPrice());
        values.put(COL_QUANTITY, book.getQuantity());
        values.put(COL_CATEGORY, book.getCategory());
        return db.update(TABLE_BOOKS, values, COL_BOOK_ID + "=?",
                new String[]{String.valueOf(book.getId())});
    }

    public int deleteBook(int bookId) {
        SQLiteDatabase db = this.getWritableDatabase();
        return db.delete(TABLE_BOOKS, COL_BOOK_ID + "=?",
                new String[]{String.valueOf(bookId)});
    }

    public List<Book> getAllBooks() {
        List<Book> books = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_BOOKS, null, null, null, null, null, COL_TITLE + " ASC");

        if (cursor.moveToFirst()) {
            do {
                Book book = new Book();
                book.setId(cursor.getInt(cursor.getColumnIndexOrThrow(COL_BOOK_ID)));
                book.setTitle(cursor.getString(cursor.getColumnIndexOrThrow(COL_TITLE)));
                book.setAuthor(cursor.getString(cursor.getColumnIndexOrThrow(COL_AUTHOR)));
                book.setIsbn(cursor.getString(cursor.getColumnIndexOrThrow(COL_ISBN)));
                book.setPrice(cursor.getDouble(cursor.getColumnIndexOrThrow(COL_PRICE)));
                book.setQuantity(cursor.getInt(cursor.getColumnIndexOrThrow(COL_QUANTITY)));
                book.setCategory(cursor.getString(cursor.getColumnIndexOrThrow(COL_CATEGORY)));
                books.add(book);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return books;
    }

    public Book getBookById(int id) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_BOOKS, null, COL_BOOK_ID + "=?",
                new String[]{String.valueOf(id)}, null, null, null);

        Book book = null;
        if (cursor.moveToFirst()) {
            book = new Book();
            book.setId(cursor.getInt(cursor.getColumnIndexOrThrow(COL_BOOK_ID)));
            book.setTitle(cursor.getString(cursor.getColumnIndexOrThrow(COL_TITLE)));
            book.setAuthor(cursor.getString(cursor.getColumnIndexOrThrow(COL_AUTHOR)));
            book.setIsbn(cursor.getString(cursor.getColumnIndexOrThrow(COL_ISBN)));
            book.setPrice(cursor.getDouble(cursor.getColumnIndexOrThrow(COL_PRICE)));
            book.setQuantity(cursor.getInt(cursor.getColumnIndexOrThrow(COL_QUANTITY)));
            book.setCategory(cursor.getString(cursor.getColumnIndexOrThrow(COL_CATEGORY)));
        }
        cursor.close();
        return book;
    }

    // ==================== Customer Operations ====================

    public long insertCustomer(Customer customer) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_CUSTOMER_NAME, customer.getName());
        values.put(COL_PHONE, customer.getPhone());
        values.put(COL_EMAIL, customer.getEmail());
        values.put(COL_ADDRESS, customer.getAddress());
        return db.insert(TABLE_CUSTOMERS, null, values);
    }

    public List<Customer> getAllCustomers() {
        List<Customer> customers = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_CUSTOMERS, null, null, null, null, null, COL_CUSTOMER_NAME + " ASC");

        if (cursor.moveToFirst()) {
            do {
                Customer customer = new Customer();
                customer.setId(cursor.getInt(cursor.getColumnIndexOrThrow(COL_CUSTOMER_ID)));
                customer.setName(cursor.getString(cursor.getColumnIndexOrThrow(COL_CUSTOMER_NAME)));
                customer.setPhone(cursor.getString(cursor.getColumnIndexOrThrow(COL_PHONE)));
                customer.setEmail(cursor.getString(cursor.getColumnIndexOrThrow(COL_EMAIL)));
                customer.setAddress(cursor.getString(cursor.getColumnIndexOrThrow(COL_ADDRESS)));
                customers.add(customer);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return customers;
    }

    // ==================== Order Operations ====================

    public long insertOrder(Order order) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_ORDER_CUSTOMER_ID, order.getCustomerId());
        values.put(COL_ORDER_BOOK_ID, order.getBookId());
        values.put(COL_ORDER_QUANTITY, order.getQuantity());
        values.put(COL_TOTAL_PRICE, order.getTotalPrice());
        values.put(COL_STATUS, order.getStatus());

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
        values.put(COL_ORDER_DATE, sdf.format(new Date()));

        return db.insert(TABLE_ORDERS, null, values);
    }

    public int updateOrderStatus(int orderId, String status) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_STATUS, status);
        return db.update(TABLE_ORDERS, values, COL_ORDER_ID + "=?",
                new String[]{String.valueOf(orderId)});
    }

    public List<Order> getAllOrders() {
        List<Order> orders = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        String query = "SELECT o.*, c." + COL_CUSTOMER_NAME + " AS customer_name, b." + COL_TITLE + " AS book_title "
                + "FROM " + TABLE_ORDERS + " o "
                + "LEFT JOIN " + TABLE_CUSTOMERS + " c ON o." + COL_ORDER_CUSTOMER_ID + " = c." + COL_CUSTOMER_ID + " "
                + "LEFT JOIN " + TABLE_BOOKS + " b ON o." + COL_ORDER_BOOK_ID + " = b." + COL_BOOK_ID + " "
                + "ORDER BY o." + COL_ORDER_DATE + " DESC";

        Cursor cursor = db.rawQuery(query, null);

        if (cursor.moveToFirst()) {
            do {
                Order order = new Order();
                order.setId(cursor.getInt(cursor.getColumnIndexOrThrow(COL_ORDER_ID)));
                order.setCustomerId(cursor.getInt(cursor.getColumnIndexOrThrow(COL_ORDER_CUSTOMER_ID)));
                order.setBookId(cursor.getInt(cursor.getColumnIndexOrThrow(COL_ORDER_BOOK_ID)));
                order.setQuantity(cursor.getInt(cursor.getColumnIndexOrThrow(COL_ORDER_QUANTITY)));
                order.setTotalPrice(cursor.getDouble(cursor.getColumnIndexOrThrow(COL_TOTAL_PRICE)));
                order.setStatus(cursor.getString(cursor.getColumnIndexOrThrow(COL_STATUS)));
                order.setOrderDate(cursor.getString(cursor.getColumnIndexOrThrow(COL_ORDER_DATE)));
                order.setCustomerName(cursor.getString(cursor.getColumnIndexOrThrow("customer_name")));
                order.setBookTitle(cursor.getString(cursor.getColumnIndexOrThrow("book_title")));
                orders.add(order);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return orders;
    }
}
