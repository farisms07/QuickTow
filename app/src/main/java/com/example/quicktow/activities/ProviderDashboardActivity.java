package com.example.quicktow.activities;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.quicktow.DatabaseHelper;
import com.example.quicktow.R;
import com.example.quicktow.adapters.ServiceRequestAdapter;
import com.example.quicktow.models.ServiceRequest;

import java.util.ArrayList;
import java.util.List;

public class ProviderDashboardActivity extends AppCompatActivity implements ServiceRequestAdapter.OnRequestInteractionListener {

    private RecyclerView requestsRecyclerView;
    private ServiceRequestAdapter adapter;
    private List<ServiceRequest> requestList;
    private DatabaseHelper dbHelper;
    private String providerId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_provider_dashboard);

        dbHelper = new DatabaseHelper(this);
        SharedPreferences sharedPref = getSharedPreferences("QuickTowPrefs", Context.MODE_PRIVATE);
        providerId = sharedPref.getString("userId", null);

        if (providerId == null) {
            startActivity(new Intent(this, LoginActivity.class));
            finish();
            return;
        }

        requestsRecyclerView = findViewById(R.id.requests_recycler_view);
        requestsRecyclerView.setLayoutManager(new LinearLayoutManager(this));

        requestList = new ArrayList<>();
        adapter = new ServiceRequestAdapter(requestList, this);
        requestsRecyclerView.setAdapter(adapter);
    }

    @Override
    protected void onResume() {
        super.onResume();
        fetchPendingRequests();
    }

    private void fetchPendingRequests() {
        requestList.clear();
        Cursor cursor = dbHelper.getAllRequests();
        if (cursor != null && cursor.moveToFirst()) {
            int reqIdIdx = cursor.getColumnIndex(DatabaseHelper.COLUMN_REQ_ID);
            int userIdIdx = cursor.getColumnIndex(DatabaseHelper.COLUMN_USER_ID);
            int locIdx = cursor.getColumnIndex(DatabaseHelper.COLUMN_LOCATION);
            int vTypeIdx = cursor.getColumnIndex(DatabaseHelper.COLUMN_VEHICLE_TYPE);
            int vModelIdx = cursor.getColumnIndex(DatabaseHelper.COLUMN_VEHICLE_MODEL);
            int issueIdx = cursor.getColumnIndex(DatabaseHelper.COLUMN_ISSUE);
            int statusIdx = cursor.getColumnIndex(DatabaseHelper.COLUMN_STATUS);
            int provIdIdx = cursor.getColumnIndex(DatabaseHelper.COLUMN_PROVIDER_ID);
            int payStatusIdx = cursor.getColumnIndex(DatabaseHelper.COLUMN_PAYMENT_STATUS);

            do {
                if (reqIdIdx != -1 && userIdIdx != -1 && locIdx != -1 && vTypeIdx != -1 && vModelIdx != -1 && issueIdx != -1 && statusIdx != -1 && provIdIdx != -1 && payStatusIdx != -1) {
                    String status = cursor.getString(statusIdx);
                    if ("pending".equals(status)) {
                        String requestId = String.valueOf(cursor.getInt(reqIdIdx));
                        String uId = String.valueOf(cursor.getInt(userIdIdx));
                        String location = cursor.getString(locIdx);
                        String vehicleType = cursor.getString(vTypeIdx);
                        String vehicleModel = cursor.getString(vModelIdx);
                        String issue = cursor.getString(issueIdx);
                        
                        ServiceRequest request = new ServiceRequest(requestId, uId, location, vehicleType, vehicleModel, issue);
                        request.status = status;
                        request.providerId = String.valueOf(cursor.getInt(provIdIdx));
                        request.paymentStatus = cursor.getString(payStatusIdx);
                        
                        requestList.add(request);
                    }
                }
            } while (cursor.moveToNext());
            cursor.close();
        }
        adapter.notifyDataSetChanged();
    }

    @Override
    public void onAccept(ServiceRequest request) {
        dbHelper.updateRequestStatus(request.requestId, "accepted", providerId);
        Toast.makeText(this, "Request accepted.", Toast.LENGTH_SHORT).show();
        Intent intent = new Intent(ProviderDashboardActivity.this, RequestDetailsActivity.class);
        intent.putExtra("requestId", request.requestId);
        startActivity(intent);
    }

    @Override
    public void onDecline(ServiceRequest request) {
        requestList.remove(request);
        adapter.notifyDataSetChanged();
        Toast.makeText(this, "Request declined.", Toast.LENGTH_SHORT).show();
    }
}
