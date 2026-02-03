package com.example.quicktow;

import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class UserDashboardActivity extends AppCompatActivity {

    private SQLiteDatabase mDatabase;
    private RecyclerView recyclerView;
    private MechanicResponseAdapter adapter;
    private List<MechanicResponse> responseList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_dashboard);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        init();
    }

    private void init(){
        mDatabase = openOrCreateDatabase(UserReqListActivity.DATABASE_NAME, MODE_PRIVATE, null);

        recyclerView = findViewById(R.id.mechanic_responses_recyclerview);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        responseList = new ArrayList<>();
        adapter = new MechanicResponseAdapter(this, responseList, mDatabase);
        recyclerView.setAdapter(adapter);

        Button requestAssistanceButton = findViewById(R.id.request_assistance_button);
        requestAssistanceButton.setOnClickListener(v -> {
            // TODO: Create and launch RequestAssistanceActivity
            Toast.makeText(UserDashboardActivity.this, "Request Assistance Clicked!", Toast.LENGTH_SHORT).show();
        });

        showMechanicResponses();
    }

    private void showMechanicResponses() {
        responseList.clear();
        Cursor cursor = mDatabase.rawQuery("SELECT * FROM UserRequestDB WHERE status = ?", new String[]{"Responded"});

        if (cursor.moveToFirst()) {
            do {
                responseList.add(new MechanicResponse(
                        cursor.getInt(0),
                        cursor.getString(1), // Assuming mechanic name is in the second column
                        cursor.getString(2), // Assuming complaint title is in the third column
                        cursor.getString(3), // Assuming complaint description is in the fourth column
                        cursor.getString(4),  // Assuming estimated cost is in the fifth column
                        cursor.getString(5)
                ));
            } while (cursor.moveToNext());
        }

        cursor.close();
        adapter.notifyDataSetChanged();
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            onBackPressed();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
