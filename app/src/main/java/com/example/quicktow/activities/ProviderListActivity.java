package com.example.quicktow.activities;

import android.database.Cursor;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.quicktow.DatabaseHelper;
import com.example.quicktow.R;
import com.example.quicktow.adapters.ProviderAdapter;
import com.example.quicktow.models.ServiceProvider;

import java.util.ArrayList;
import java.util.List;

public class ProviderListActivity extends AppCompatActivity {

    private RecyclerView providersRecyclerView;
    private ProviderAdapter adapter;
    private List<ServiceProvider> providerList;
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_provider_list);

        dbHelper = new DatabaseHelper(this);
        providersRecyclerView = findViewById(R.id.providers_recycler_view);
        providersRecyclerView.setLayoutManager(new LinearLayoutManager(this));

        providerList = new ArrayList<>();
        adapter = new ProviderAdapter(providerList);
        providersRecyclerView.setAdapter(adapter);

        fetchProviders();
    }

    private void fetchProviders() {
        providerList.clear();
        Cursor cursor = dbHelper.getReadableDatabase().query(DatabaseHelper.TABLE_PROVIDERS, null, null, null, null, null, null);
        if (cursor != null && cursor.moveToFirst()) {
            int nameIdx = cursor.getColumnIndex(DatabaseHelper.COLUMN_NAME);
            int emailIdx = cursor.getColumnIndex(DatabaseHelper.COLUMN_EMAIL);
            int phoneIdx = cursor.getColumnIndex(DatabaseHelper.COLUMN_PHONE);

            do {
                if (nameIdx != -1 && emailIdx != -1 && phoneIdx != -1) {
                    ServiceProvider provider = new ServiceProvider(cursor.getString(nameIdx), cursor.getString(emailIdx), cursor.getString(phoneIdx));
                    providerList.add(provider);
                }
            } while (cursor.moveToNext());
            cursor.close();
        }
        adapter.notifyDataSetChanged();
    }
}
