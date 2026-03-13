package com.example.quicktow.activities;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.quicktow.DatabaseHelper;
import com.example.quicktow.R;

public class LoginActivity extends AppCompatActivity {

    private EditText emailEditText, passwordEditText;
    private RadioGroup roleRadioGroup;
    private Button loginButton, registerButton;
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        dbHelper = new DatabaseHelper(this);

        emailEditText = findViewById(R.id.email);
        passwordEditText = findViewById(R.id.password);
        roleRadioGroup = findViewById(R.id.role_radio_group);
        loginButton = findViewById(R.id.login_button);
        registerButton = findViewById(R.id.register_button);

        loginButton.setOnClickListener(v -> loginUser());
        registerButton.setOnClickListener(v -> startActivity(new Intent(LoginActivity.this, RegisterActivity.class)));
    }

    private void loginUser() {
        String email = emailEditText.getText().toString().trim();
        String password = passwordEditText.getText().toString().trim();
        int selectedRoleId = roleRadioGroup.getCheckedRadioButtonId();

        if (email.isEmpty() || password.isEmpty() || selectedRoleId == -1) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        String role = "";
        if (selectedRoleId == R.id.role_user) {
            role = "user";
        } else if (selectedRoleId == R.id.role_provider) {
            role = "provider";
        } else if (selectedRoleId == R.id.role_admin) {
            role = "admin";
        }

        if (role.equals("admin")) {
            if ("admin@quicktow.com".equals(email) && "admin123".equals(password)) {
                saveSession("-1", email, role); // Admin ID -1
                navigateToDashboard(selectedRoleId);
            } else {
                Toast.makeText(this, "Invalid admin credentials.", Toast.LENGTH_SHORT).show();
            }
        } else {
            if (dbHelper.checkUser(email, password, role)) {
                Cursor cursor = dbHelper.getUserByEmail(email, role);
                if (cursor != null && cursor.moveToFirst()) {
                    int idIndex = cursor.getColumnIndex(DatabaseHelper.COLUMN_ID);
                    if (idIndex != -1) {
                        String userId = String.valueOf(cursor.getInt(idIndex));
                        saveSession(userId, email, role);
                        navigateToDashboard(selectedRoleId);
                    }
                    cursor.close();
                }
            } else {
                Toast.makeText(LoginActivity.this, "Authentication failed. Check email, password, and role.",
                        Toast.LENGTH_SHORT).show();
            }
        }
    }

    private void saveSession(String userId, String email, String role) {
        SharedPreferences sharedPref = getSharedPreferences("QuickTowPrefs", Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPref.edit();
        editor.putString("userId", userId);
        editor.putString("email", email);
        editor.putString("role", role);
        editor.putBoolean("isLoggedIn", true);
        editor.apply();
    }

    private void navigateToDashboard(int selectedRoleId) {
        Intent intent;
        if (selectedRoleId == R.id.role_user) {
            intent = new Intent(LoginActivity.this, HomeActivity.class);
        } else if (selectedRoleId == R.id.role_provider) {
            intent = new Intent(LoginActivity.this, ProviderDashboardActivity.class);
        } else if (selectedRoleId == R.id.role_admin) {
            intent = new Intent(LoginActivity.this, AdminDashboardActivity.class);
        } else {
            Toast.makeText(this, "Invalid role selected.", Toast.LENGTH_SHORT).show();
            return;
        }
        startActivity(intent);
        finish();
    }
}
