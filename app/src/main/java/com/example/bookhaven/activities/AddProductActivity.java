package com.example.bookhaven.activities;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.bookhaven.R;
import com.example.bookhaven.database.DatabaseHelper;
import com.example.bookhaven.models.Book;

public class AddProductActivity extends AppCompatActivity {

    private EditText etTitle, etAuthor, etIsbn, etPrice, etQuantity, etCategory;
    private Button btnSave;
    private TextView tvScreenTitle;
    private DatabaseHelper dbHelper;
    private int bookId = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_product);

        dbHelper = DatabaseHelper.getInstance(this);

        tvScreenTitle = findViewById(R.id.tvScreenTitle);
        etTitle = findViewById(R.id.etTitle);
        etAuthor = findViewById(R.id.etAuthor);
        etIsbn = findViewById(R.id.etIsbn);
        etPrice = findViewById(R.id.etPrice);
        etQuantity = findViewById(R.id.etQuantity);
        etCategory = findViewById(R.id.etCategory);
        btnSave = findViewById(R.id.btnSave);

        bookId = getIntent().getIntExtra("BOOK_ID", -1);

        if (bookId != -1) {
            tvScreenTitle.setText(R.string.edit_book);
            btnSave.setText(R.string.update);
            loadBookData();
        }

        btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveBook();
            }
        });
    }

    private void loadBookData() {
        Book book = dbHelper.getBookById(bookId);
        if (book != null) {
            etTitle.setText(book.getTitle());
            etAuthor.setText(book.getAuthor());
            etIsbn.setText(book.getIsbn());
            etPrice.setText(String.valueOf(book.getPrice()));
            etQuantity.setText(String.valueOf(book.getQuantity()));
            etCategory.setText(book.getCategory());
        }
    }

    private void saveBook() {
        String title = etTitle.getText().toString().trim();
        String author = etAuthor.getText().toString().trim();
        String isbn = etIsbn.getText().toString().trim();
        String priceStr = etPrice.getText().toString().trim();
        String quantityStr = etQuantity.getText().toString().trim();
        String category = etCategory.getText().toString().trim();

        if (title.isEmpty() || author.isEmpty() || priceStr.isEmpty()) {
            Toast.makeText(this, "Title, Author, and Price are required", Toast.LENGTH_SHORT).show();
            return;
        }

        double price;
        int quantity;

        try {
            price = Double.parseDouble(priceStr);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Invalid price format", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            quantity = quantityStr.isEmpty() ? 0 : Integer.parseInt(quantityStr);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Invalid quantity format", Toast.LENGTH_SHORT).show();
            return;
        }

        Book book = new Book();
        book.setTitle(title);
        book.setAuthor(author);
        book.setIsbn(isbn);
        book.setPrice(price);
        book.setQuantity(quantity);
        book.setCategory(category);

        if (bookId != -1) {
            book.setId(bookId);
            dbHelper.updateBook(book);
            Toast.makeText(this, "Book updated successfully", Toast.LENGTH_SHORT).show();
        } else {
            dbHelper.insertBook(book);
            Toast.makeText(this, "Book added successfully", Toast.LENGTH_SHORT).show();
        }

        finish();
    }
}
