package com.example.quicktow.activities;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.quicktow.DatabaseHelper;
import com.example.quicktow.R;
import com.example.quicktow.models.ServiceRequest;

public class HomeActivity extends AppCompatActivity {

    private Button requestAssistanceButton, payNowButton, rateServiceButton;
    private TextView serviceStatusTextView;
    private DatabaseHelper dbHelper;
    private String userId;
    private ServiceRequest currentRequest;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        dbHelper = new DatabaseHelper(this);
        SharedPreferences sharedPref = getSharedPreferences("QuickTowPrefs", Context.MODE_PRIVATE);
        userId = sharedPref.getString("userId", null);

        if (userId == null) {
            startActivity(new Intent(this, LoginActivity.class));
            finish();
            return;
        }

        requestAssistanceButton = findViewById(R.id.request_assistance_button);
        serviceStatusTextView = findViewById(R.id.service_status_textview);
        payNowButton = findViewById(R.id.pay_now_button);
        rateServiceButton = findViewById(R.id.rate_service_button);

        requestAssistanceButton.setOnClickListener(v -> {
            startActivity(new Intent(HomeActivity.this, UserRequestActivity.class));
        });

        serviceStatusTextView.setOnClickListener(v -> {
            if (currentRequest != null && "accepted".equals(currentRequest.status)) {
                Intent intent = new Intent(HomeActivity.this, ProviderInfoActivity.class);
                intent.putExtra("providerId", currentRequest.providerId);
                startActivity(intent);
            } else {
                Toast.makeText(this, "No accepted request found.", Toast.LENGTH_SHORT).show();
            }
        });

        payNowButton.setOnClickListener(v -> {
            if (currentRequest != null) {
                Intent intent = new Intent(HomeActivity.this, PaymentActivity.class);
                intent.putExtra("requestId", currentRequest.requestId);
                startActivity(intent);
            }
        });

        rateServiceButton.setOnClickListener(v -> {
            if (currentRequest != null) {
                Intent intent = new Intent(HomeActivity.this, RatingActivity.class);
                intent.putExtra("providerId", currentRequest.providerId);
                startActivity(intent);
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        fetchLatestRequestStatus();
    }

    private void fetchLatestRequestStatus() {
        Cursor cursor = dbHelper.getRequestsByUser(userId);
        if (cursor != null && cursor.moveToLast()) {
            int reqIdIdx = cursor.getColumnIndex(DatabaseHelper.COLUMN_REQ_ID);
            int userIdIdx = cursor.getColumnIndex(DatabaseHelper.COLUMN_USER_ID);
            int locIdx = cursor.getColumnIndex(DatabaseHelper.COLUMN_LOCATION);
            int vTypeIdx = cursor.getColumnIndex(DatabaseHelper.COLUMN_VEHICLE_TYPE);
            int vModelIdx = cursor.getColumnIndex(DatabaseHelper.COLUMN_VEHICLE_MODEL);
            int issueIdx = cursor.getColumnIndex(DatabaseHelper.COLUMN_ISSUE);
            int statusIdx = cursor.getColumnIndex(DatabaseHelper.COLUMN_STATUS);
            int provIdIdx = cursor.getColumnIndex(DatabaseHelper.COLUMN_PROVIDER_ID);
            int payStatusIdx = cursor.getColumnIndex(DatabaseHelper.COLUMN_PAYMENT_STATUS);

            if (reqIdIdx != -1 && userIdIdx != -1 && locIdx != -1 && vTypeIdx != -1 && vModelIdx != -1 && issueIdx != -1 && statusIdx != -1 && provIdIdx != -1 && payStatusIdx != -1) {
                String requestId = String.valueOf(cursor.getInt(reqIdIdx));
                String uId = String.valueOf(cursor.getInt(userIdIdx));
                String location = cursor.getString(locIdx);
                String vehicleType = cursor.getString(vTypeIdx);
                String vehicleModel = cursor.getString(vModelIdx);
                String issue = cursor.getString(issueIdx);
                
                currentRequest = new ServiceRequest(requestId, uId, location, vehicleType, vehicleModel, issue);
                currentRequest.status = cursor.getString(statusIdx);
                currentRequest.providerId = String.valueOf(cursor.getInt(provIdIdx));
                currentRequest.paymentStatus = cursor.getString(payStatusIdx);

                serviceStatusTextView.setText("Service Status: " + currentRequest.status);
                
                if ("completed".equals(currentRequest.status) && "unpaid".equals(currentRequest.paymentStatus)) {
                    payNowButton.setVisibility(View.VISIBLE);
                } else {
                    payNowButton.setVisibility(View.GONE);
                }

                if ("paid".equals(currentRequest.paymentStatus)) {
                    rateServiceButton.setVisibility(View.VISIBLE);
                } else {
                    rateServiceButton.setVisibility(View.GONE);
                }
            }
            cursor.close();
        } else {
            serviceStatusTextView.setText("Service Status: No active requests");
            payNowButton.setVisibility(View.GONE);
            rateServiceButton.setVisibility(View.GONE);
        }
    }
}
