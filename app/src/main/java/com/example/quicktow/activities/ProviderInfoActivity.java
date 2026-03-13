package com.example.quicktow.activities;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.quicktow.DatabaseHelper;
import com.example.quicktow.R;

public class ProviderInfoActivity extends AppCompatActivity {

    private TextView providerNameTextView, providerPhoneTextView;
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_provider_info);

        dbHelper = new DatabaseHelper(this);

        providerNameTextView = findViewById(R.id.provider_name);
        providerPhoneTextView = findViewById(R.id.provider_phone);

        String providerId = getIntent().getStringExtra("providerId");
        if (providerId != null) {
            fetchProviderInfo(providerId);
        } else {
            Toast.makeText(this, "Provider ID not found.", Toast.LENGTH_SHORT).show();
        }
    }

    private void fetchProviderInfo(String providerId) {
        Cursor cursor = dbHelper.getReadableDatabase().query(DatabaseHelper.TABLE_PROVIDERS, null, 
                DatabaseHelper.COLUMN_ID + " = ?", new String[]{providerId}, null, null, null);
        
        if (cursor != null && cursor.moveToFirst()) {
            int nameIdx = cursor.getColumnIndex(DatabaseHelper.COLUMN_NAME);
            int phoneIdx = cursor.getColumnIndex(DatabaseHelper.COLUMN_PHONE);
            
            if (nameIdx != -1 && phoneIdx != -1) {
                providerNameTextView.setText("Provider Name: " + cursor.getString(nameIdx));
                providerPhoneTextView.setText("Provider Phone: " + cursor.getString(phoneIdx));
            }
            cursor.close();
        } else {
            Toast.makeText(this, "Provider not found.", Toast.LENGTH_SHORT).show();
        }
    }
}
