package com.example.quicktow;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import java.util.ArrayList;
import java.util.List;

public class AdminDashboardActivity extends AppCompatActivity {

    Button gatepass,alert;
    private SQLiteDatabase mDatabase;
    private RecyclerView recyclerView;
    private AdminMechanicResponseAdapter adapter;
    private List<MechanicResponse> responseList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_dashboard);
        gatepass=findViewById(R.id.admingatepassrequestbt);
        alert=findViewById(R.id.adminalertbt);

        mDatabase = openOrCreateDatabase(UserReqListActivity.DATABASE_NAME, MODE_PRIVATE, null);

        recyclerView = findViewById(R.id.admin_mechanic_responses_recyclerview);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        responseList = new ArrayList<>();
        adapter = new AdminMechanicResponseAdapter(this, responseList);
        recyclerView.setAdapter(adapter);

        gatepass.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i=new Intent(getApplicationContext(),UserFeedbackActivity.class);
                startActivity(i);
            }
        });
        alert.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i=new Intent(getApplicationContext(),ElecResponseViewActivity.class);
                startActivity(i);
            }
        });

        showMechanicResponses();
    }

    private void showMechanicResponses() {
        responseList.clear();
        Cursor cursor = mDatabase.rawQuery("SELECT * FROM UserRequestDB WHERE status = ? OR status = ?", new String[]{"Approved", "Declined"});

        if (cursor.moveToFirst()) {
            do {
                responseList.add(new MechanicResponse(
                        cursor.getInt(0),
                        cursor.getString(6), // mechanicName
                        cursor.getString(2), // complaintTitle
                        cursor.getString(3), // complaintDescription
                        cursor.getString(7),  // estimatedCost
                        cursor.getString(9)
                ));
            } while (cursor.moveToNext());
        }

        cursor.close();
        adapter.notifyDataSetChanged();
    }
}
