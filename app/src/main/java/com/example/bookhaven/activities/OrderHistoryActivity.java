package com.example.bookhaven.activities;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.bookhaven.R;
import com.example.bookhaven.adapters.OrderAdapter;
import com.example.bookhaven.database.DatabaseHelper;
import com.example.bookhaven.models.Order;

import java.util.List;

public class OrderHistoryActivity extends AppCompatActivity implements OrderAdapter.OnOrderStatusChangeListener {

    private RecyclerView rvOrders;
    private TextView tvEmpty;
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order_history);

        dbHelper = DatabaseHelper.getInstance(this);
        rvOrders = findViewById(R.id.rvOrders);
        tvEmpty = findViewById(R.id.tvEmpty);

        rvOrders.setLayoutManager(new LinearLayoutManager(this));
        loadOrders();
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadOrders();
    }

    private void loadOrders() {
        List<Order> orders = dbHelper.getAllOrders();

        if (orders.isEmpty()) {
            tvEmpty.setVisibility(View.VISIBLE);
            rvOrders.setVisibility(View.GONE);
        } else {
            tvEmpty.setVisibility(View.GONE);
            rvOrders.setVisibility(View.VISIBLE);
            OrderAdapter adapter = new OrderAdapter(orders, this);
            rvOrders.setAdapter(adapter);
        }
    }

    @Override
    public void onStatusChange(Order order, String newStatus) {
        dbHelper.updateOrderStatus(order.getId(), newStatus);
        loadOrders();
    }
}
