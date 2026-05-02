package com.example.bookhaven.activities;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.bookhaven.R;
import com.example.bookhaven.database.DatabaseHelper;
import com.example.bookhaven.models.Book;
import com.example.bookhaven.models.Customer;
import com.example.bookhaven.models.Order;

import java.util.ArrayList;
import java.util.List;

public class CustomerOrderActivity extends AppCompatActivity {

    private Spinner spinnerCustomer, spinnerBook;
    private EditText etOrderQuantity, etCustomerName, etCustomerPhone, etCustomerEmail, etCustomerAddress;
    private TextView tvTotalPrice;
    private Button btnCreateOrder, btnAddCustomer;
    private DatabaseHelper dbHelper;

    private List<Customer> customers;
    private List<Book> books;
    private Customer selectedCustomer;
    private Book selectedBook;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_customer_order);

        dbHelper = DatabaseHelper.getInstance(this);

        spinnerCustomer = findViewById(R.id.spinnerCustomer);
        spinnerBook = findViewById(R.id.spinnerBook);
        etOrderQuantity = findViewById(R.id.etOrderQuantity);
        tvTotalPrice = findViewById(R.id.tvTotalPrice);
        btnCreateOrder = findViewById(R.id.btnCreateOrder);

        etCustomerName = findViewById(R.id.etCustomerName);
        etCustomerPhone = findViewById(R.id.etCustomerPhone);
        etCustomerEmail = findViewById(R.id.etCustomerEmail);
        etCustomerAddress = findViewById(R.id.etCustomerAddress);
        btnAddCustomer = findViewById(R.id.btnAddCustomer);

        loadCustomers();
        loadBooks();

        spinnerCustomer.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if (position > 0) {
                    selectedCustomer = customers.get(position - 1);
                } else {
                    selectedCustomer = null;
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                selectedCustomer = null;
            }
        });

        spinnerBook.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if (position > 0) {
                    selectedBook = books.get(position - 1);
                    calculateTotal();
                } else {
                    selectedBook = null;
                    tvTotalPrice.setText("Total: UGX 0.00");
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                selectedBook = null;
            }
        });

        btnAddCustomer.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                addNewCustomer();
            }
        });

        btnCreateOrder.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                createOrder();
            }
        });
    }

    private void loadCustomers() {
        customers = dbHelper.getAllCustomers();
        List<String> customerNames = new ArrayList<>();
        customerNames.add("-- Select Customer --");
        for (Customer c : customers) {
            customerNames.add(c.getName() + " (" + c.getPhone() + ")");
        }
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, customerNames);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerCustomer.setAdapter(adapter);
    }

    private void loadBooks() {
        books = dbHelper.getAllBooks();
        List<String> bookNames = new ArrayList<>();
        bookNames.add("-- Select Book --");
        for (Book b : books) {
            bookNames.add(b.getTitle() + " - UGX " + String.format("%.0f", b.getPrice()));
        }
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, bookNames);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerBook.setAdapter(adapter);
    }

    private void calculateTotal() {
        String qtyStr = etOrderQuantity.getText().toString().trim();
        int qty = qtyStr.isEmpty() ? 1 : Integer.parseInt(qtyStr);
        if (selectedBook != null) {
            double total = selectedBook.getPrice() * qty;
            tvTotalPrice.setText("Total: UGX " + String.format("%.0f", total));
        }
    }

    private void addNewCustomer() {
        String name = etCustomerName.getText().toString().trim();
        String phone = etCustomerPhone.getText().toString().trim();
        String email = etCustomerEmail.getText().toString().trim();
        String address = etCustomerAddress.getText().toString().trim();

        if (name.isEmpty()) {
            Toast.makeText(this, "Customer name is required", Toast.LENGTH_SHORT).show();
            return;
        }

        Customer customer = new Customer();
        customer.setName(name);
        customer.setPhone(phone);
        customer.setEmail(email);
        customer.setAddress(address);

        dbHelper.insertCustomer(customer);
        Toast.makeText(this, "Customer added successfully", Toast.LENGTH_SHORT).show();

        etCustomerName.setText("");
        etCustomerPhone.setText("");
        etCustomerEmail.setText("");
        etCustomerAddress.setText("");

        loadCustomers();
    }

    private void createOrder() {
        if (selectedCustomer == null) {
            Toast.makeText(this, "Please select a customer", Toast.LENGTH_SHORT).show();
            return;
        }

        if (selectedBook == null) {
            Toast.makeText(this, "Please select a book", Toast.LENGTH_SHORT).show();
            return;
        }

        String qtyStr = etOrderQuantity.getText().toString().trim();
        int quantity;
        try {
            quantity = qtyStr.isEmpty() ? 1 : Integer.parseInt(qtyStr);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Invalid quantity", Toast.LENGTH_SHORT).show();
            return;
        }

        if (quantity <= 0) {
            Toast.makeText(this, "Quantity must be at least 1", Toast.LENGTH_SHORT).show();
            return;
        }

        if (quantity > selectedBook.getQuantity()) {
            Toast.makeText(this, "Not enough stock available", Toast.LENGTH_SHORT).show();
            return;
        }

        double totalPrice = selectedBook.getPrice() * quantity;

        Order order = new Order();
        order.setCustomerId(selectedCustomer.getId());
        order.setBookId(selectedBook.getId());
        order.setQuantity(quantity);
        order.setTotalPrice(totalPrice);
        order.setStatus("Pending");

        long result = dbHelper.insertOrder(order);

        if (result != -1) {
            // Update book stock
            selectedBook.setQuantity(selectedBook.getQuantity() - quantity);
            dbHelper.updateBook(selectedBook);

            Toast.makeText(this, "Order created successfully!", Toast.LENGTH_SHORT).show();
            finish();
        } else {
            Toast.makeText(this, "Failed to create order", Toast.LENGTH_SHORT).show();
        }
    }
}
