package com.example.bookhaven.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import com.example.bookhaven.R;

public class DashboardActivity extends AppCompatActivity {

    private String userType;
    private String username;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        userType = getIntent().getStringExtra("USER_TYPE");
        username = getIntent().getStringExtra("USERNAME");

        TextView tvWelcome = findViewById(R.id.tvWelcome);
        tvWelcome.setText("Welcome, " + username);

        TextView tvRole = findViewById(R.id.tvRole);
        tvRole.setText(userType.substring(0, 1).toUpperCase() + userType.substring(1));

        CardView cardProducts = findViewById(R.id.cardProducts);
        CardView cardNewOrder = findViewById(R.id.cardNewOrder);
        CardView cardOrderHistory = findViewById(R.id.cardOrderHistory);
        CardView cardLogout = findViewById(R.id.cardLogout);

        cardProducts.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(DashboardActivity.this, ProductListActivity.class);
                intent.putExtra("USER_TYPE", userType);
                startActivity(intent);
            }
        });

        cardNewOrder.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(DashboardActivity.this, CustomerOrderActivity.class);
                startActivity(intent);
            }
        });

        cardOrderHistory.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(DashboardActivity.this, OrderHistoryActivity.class);
                startActivity(intent);
            }
        });

        cardLogout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(DashboardActivity.this, LoginActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(intent);
                finish();
            }
        });
    }
}
