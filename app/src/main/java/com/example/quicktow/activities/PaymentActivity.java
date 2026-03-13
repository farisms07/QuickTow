package com.example.quicktow.activities;

import android.content.ContentValues;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.quicktow.DatabaseHelper;
import com.example.quicktow.R;

public class PaymentActivity extends AppCompatActivity {

    private Button confirmPaymentButton;
    private DatabaseHelper dbHelper;
    private String requestId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_payment);

        dbHelper = new DatabaseHelper(this);
        confirmPaymentButton = findViewById(R.id.confirm_payment_button);

        requestId = getIntent().getStringExtra("requestId");
        if (requestId == null) {
            Toast.makeText(this, "Request ID not found.", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        confirmPaymentButton.setOnClickListener(v -> {
            ContentValues values = new ContentValues();
            values.put(DatabaseHelper.COLUMN_PAYMENT_STATUS, "paid");
            int rows = dbHelper.getWritableDatabase().update(DatabaseHelper.TABLE_REQUESTS, values, 
                    DatabaseHelper.COLUMN_REQ_ID + " = ?", new String[]{requestId});
            
            if (rows > 0) {
                Toast.makeText(PaymentActivity.this, "Payment confirmed.", Toast.LENGTH_SHORT).show();
                finish();
            } else {
                Toast.makeText(PaymentActivity.this, "Failed to confirm payment.", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
