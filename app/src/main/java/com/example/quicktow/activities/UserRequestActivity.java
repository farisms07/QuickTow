package com.example.quicktow.activities;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.quicktow.DatabaseHelper;
import com.example.quicktow.R;
import com.example.quicktow.models.ServiceRequest;

public class UserRequestActivity extends AppCompatActivity {

    private EditText locationEditText, vehicleTypeEditText, vehicleModelEditText, issueEditText;
    private Button submitRequestButton;
    private DatabaseHelper dbHelper;
    private String userId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_request);

        dbHelper = new DatabaseHelper(this);
        
        SharedPreferences sharedPref = getSharedPreferences("QuickTowPrefs", Context.MODE_PRIVATE);
        userId = sharedPref.getString("userId", null);

        if (userId == null) {
            Toast.makeText(this, "User not logged in.", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        locationEditText = findViewById(R.id.location);
        vehicleTypeEditText = findViewById(R.id.vehicle_type);
        vehicleModelEditText = findViewById(R.id.vehicle_model);
        issueEditText = findViewById(R.id.issue);
        submitRequestButton = findViewById(R.id.submit_request_button);

        submitRequestButton.setOnClickListener(v -> submitRequest());
    }

    private void submitRequest() {
        String location = locationEditText.getText().toString().trim();
        String vehicleType = vehicleTypeEditText.getText().toString().trim();
        String vehicleModel = vehicleModelEditText.getText().toString().trim();
        String issue = issueEditText.getText().toString().trim();

        if (location.isEmpty() || vehicleType.isEmpty() || vehicleModel.isEmpty() || issue.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        // For SQLite, requestId can be handled by autoincrement in the DB, 
        // but the ServiceRequest model uses a String requestId. 
        // We'll pass null or an empty string and let the DB handle it, or use a placeholder.
        ServiceRequest request = new ServiceRequest("", userId, location, vehicleType, vehicleModel, issue);

        long id = dbHelper.addRequest(request);

        if (id != -1) {
            Toast.makeText(UserRequestActivity.this, "Request submitted successfully.", Toast.LENGTH_SHORT).show();
            finish();
        } else {
            Toast.makeText(UserRequestActivity.this, "Failed to submit request.", Toast.LENGTH_SHORT).show();
        }
    }
}
