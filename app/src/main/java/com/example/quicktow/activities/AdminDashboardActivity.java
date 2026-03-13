package com.example.quicktow.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.quicktow.R;


public class AdminDashboardActivity extends AppCompatActivity {

    private Button viewUsersButton, viewProvidersButton, viewRequestsButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_dashboard);

        viewUsersButton = findViewById(R.id.view_users_button);
        viewProvidersButton = findViewById(R.id.view_providers_button);
        viewRequestsButton = findViewById(R.id.view_requests_button);

        viewUsersButton.setOnClickListener(v -> {
            startActivity(new Intent(AdminDashboardActivity.this, UserListActivity.class));
        });

        viewProvidersButton.setOnClickListener(v -> {
            startActivity(new Intent(AdminDashboardActivity.this, ProviderListActivity.class));
        });

        viewRequestsButton.setOnClickListener(v -> {
            Toast.makeText(this, "Request list feature coming soon", Toast.LENGTH_SHORT).show();
        });
    }
}
