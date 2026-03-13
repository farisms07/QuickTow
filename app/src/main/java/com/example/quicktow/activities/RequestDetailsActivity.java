package com.example.quicktow.activities;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.quicktow.DatabaseHelper;
import com.example.quicktow.R;

public class RequestDetailsActivity extends AppCompatActivity {

    private TextView userNameTextView, userPhoneTextView, locationTextView, vehicleTypeTextView, issueTextView;
    private Button completeServiceButton;
    private DatabaseHelper dbHelper;
    private String requestId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_request_details);

        dbHelper = new DatabaseHelper(this);

        userNameTextView = findViewById(R.id.user_name);
        userPhoneTextView = findViewById(R.id.user_phone);
        locationTextView = findViewById(R.id.location);
        vehicleTypeTextView = findViewById(R.id.vehicle_type);
        issueTextView = findViewById(R.id.issue);
        completeServiceButton = findViewById(R.id.complete_service_button);

        requestId = getIntent().getStringExtra("requestId");
        if (requestId != null) {
            fetchRequestDetails();
        } else {
            Toast.makeText(this, "Request ID not found.", Toast.LENGTH_SHORT).show();
        }

        completeServiceButton.setOnClickListener(v -> completeService());
    }

    private void fetchRequestDetails() {
        Cursor cursor = dbHelper.getReadableDatabase().query(DatabaseHelper.TABLE_REQUESTS, null, 
                DatabaseHelper.COLUMN_REQ_ID + " = ?", new String[]{requestId}, null, null, null);
        
        if (cursor != null && cursor.moveToFirst()) {
            int locIdx = cursor.getColumnIndex(DatabaseHelper.COLUMN_LOCATION);
            int vTypeIdx = cursor.getColumnIndex(DatabaseHelper.COLUMN_VEHICLE_TYPE);
            int issueIdx = cursor.getColumnIndex(DatabaseHelper.COLUMN_ISSUE);
            int userIdIdx = cursor.getColumnIndex(DatabaseHelper.COLUMN_USER_ID);

            if (locIdx != -1 && vTypeIdx != -1 && issueIdx != -1 && userIdIdx != -1) {
                locationTextView.setText("Location: " + cursor.getString(locIdx));
                vehicleTypeTextView.setText("Vehicle Type: " + cursor.getString(vTypeIdx));
                issueTextView.setText("Issue: " + cursor.getString(issueIdx));
                String userId = String.valueOf(cursor.getInt(userIdIdx));
                fetchUserDetails(userId);
            }
            cursor.close();
        } else {
            Toast.makeText(this, "Request not found.", Toast.LENGTH_SHORT).show();
        }
    }

    private void fetchUserDetails(String userId) {
        Cursor cursor = dbHelper.getReadableDatabase().query(DatabaseHelper.TABLE_USERS, null, 
                DatabaseHelper.COLUMN_ID + " = ?", new String[]{userId}, null, null, null);
        
        if (cursor != null && cursor.moveToFirst()) {
            int nameIdx = cursor.getColumnIndex(DatabaseHelper.COLUMN_NAME);
            int phoneIdx = cursor.getColumnIndex(DatabaseHelper.COLUMN_PHONE);
            
            if (nameIdx != -1 && phoneIdx != -1) {
                userNameTextView.setText("User Name: " + cursor.getString(nameIdx));
                userPhoneTextView.setText("User Phone: " + cursor.getString(phoneIdx));
            }
            cursor.close();
        } else {
            Toast.makeText(this, "User not found.", Toast.LENGTH_SHORT).show();
        }
    }

    private void completeService() {
        dbHelper.updateRequestStatus(requestId, "completed", null);
        Toast.makeText(this, "Service completed.", Toast.LENGTH_SHORT).show();
        finish();
    }
}
