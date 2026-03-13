package com.example.quicktow.activities;

import android.database.Cursor;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.quicktow.DatabaseHelper;
import com.example.quicktow.R;
import com.example.quicktow.adapters.UserAdapter;
import com.example.quicktow.models.User;

import java.util.ArrayList;
import java.util.List;

public class UserListActivity extends AppCompatActivity {

    private RecyclerView usersRecyclerView;
    private UserAdapter adapter;
    private List<User> userList;
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_list);

        dbHelper = new DatabaseHelper(this);
        usersRecyclerView = findViewById(R.id.users_recycler_view);
        usersRecyclerView.setLayoutManager(new LinearLayoutManager(this));

        userList = new ArrayList<>();
        adapter = new UserAdapter(userList);
        usersRecyclerView.setAdapter(adapter);

        fetchUsers();
    }

    private void fetchUsers() {
        userList.clear();
        Cursor cursor = dbHelper.getReadableDatabase().query(DatabaseHelper.TABLE_USERS, null, null, null, null, null, null);
        if (cursor != null && cursor.moveToFirst()) {
            int nameIdx = cursor.getColumnIndex(DatabaseHelper.COLUMN_NAME);
            int emailIdx = cursor.getColumnIndex(DatabaseHelper.COLUMN_EMAIL);
            int phoneIdx = cursor.getColumnIndex(DatabaseHelper.COLUMN_PHONE);

            do {
                if (nameIdx != -1 && emailIdx != -1 && phoneIdx != -1) {
                    User user = new User(cursor.getString(nameIdx), cursor.getString(emailIdx), cursor.getString(phoneIdx));
                    userList.add(user);
                }
            } while (cursor.moveToNext());
            cursor.close();
        }
        adapter.notifyDataSetChanged();
    }
}
