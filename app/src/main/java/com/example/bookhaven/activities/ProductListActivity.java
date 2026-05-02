package com.example.bookhaven.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.bookhaven.R;
import com.example.bookhaven.adapters.BookAdapter;
import com.example.bookhaven.database.DatabaseHelper;
import com.example.bookhaven.models.Book;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.List;

public class ProductListActivity extends AppCompatActivity implements BookAdapter.OnBookClickListener {

    private RecyclerView rvBooks;
    private TextView tvEmpty;
    private FloatingActionButton fabAddBook;
    private DatabaseHelper dbHelper;
    private BookAdapter adapter;
    private String userType;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product_list);

        userType = getIntent().getStringExtra("USER_TYPE");
        dbHelper = DatabaseHelper.getInstance(this);

        rvBooks = findViewById(R.id.rvBooks);
        tvEmpty = findViewById(R.id.tvEmpty);
        fabAddBook = findViewById(R.id.fabAddBook);

        rvBooks.setLayoutManager(new LinearLayoutManager(this));

        if ("admin".equals(userType)) {
            fabAddBook.setVisibility(View.VISIBLE);
        } else {
            fabAddBook.setVisibility(View.GONE);
        }

        fabAddBook.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ProductListActivity.this, AddProductActivity.class);
                intent.putExtra("USER_TYPE", userType);
                startActivity(intent);
            }
        });

        loadBooks();
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadBooks();
    }

    private void loadBooks() {
        List<Book> books = dbHelper.getAllBooks();

        if (books.isEmpty()) {
            tvEmpty.setVisibility(View.VISIBLE);
            rvBooks.setVisibility(View.GONE);
        } else {
            tvEmpty.setVisibility(View.GONE);
            rvBooks.setVisibility(View.VISIBLE);
            adapter = new BookAdapter(books, this, "admin".equals(userType));
            rvBooks.setAdapter(adapter);
        }
    }

    @Override
    public void onEditClick(Book book) {
        Intent intent = new Intent(this, AddProductActivity.class);
        intent.putExtra("USER_TYPE", userType);
        intent.putExtra("BOOK_ID", book.getId());
        startActivity(intent);
    }

    @Override
    public void onDeleteClick(Book book) {
        dbHelper.deleteBook(book.getId());
        loadBooks();
    }
}
