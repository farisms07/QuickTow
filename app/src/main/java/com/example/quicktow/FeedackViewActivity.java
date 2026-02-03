package com.example.quicktow;

import androidx.appcompat.app.AppCompatActivity;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.ListView;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.List;

public class FeedackViewActivity extends AppCompatActivity {
    List<Feeback> employeeList;
    SQLiteDatabase mDatabase;
    ListView listViewEmployees;
    FeedackAdapter adapter;
    LoginDataBaseAdapte loginDataBaseAdapte;
    TextView name, mail, num;
    String names,mails,nums;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_feedack_view);


        listViewEmployees = (ListView) findViewById(R.id.feedbacklistview);
        employeeList = new ArrayList<>();
        //opening the database
        mDatabase = openOrCreateDatabase(UserFeedbackActivity.DATABASE_NAMEUP, MODE_PRIVATE, null);
        //this method will display the employees in the list
        showEmployeesFromDatabase();
    }

    private void showEmployeesFromDatabase() {
        Cursor cursorEmployees = mDatabase.rawQuery("SELECT * FROM UserFeedBackDB", null);
        //if the cursor has some data
        if (cursorEmployees.moveToFirst()) {
            //looping through all the records
            do {
                //pushing each record in the employee list
                employeeList.add(new Feeback(
                        cursorEmployees.getString(0),
                        cursorEmployees.getString(1),
                        cursorEmployees.getString(2),
                        cursorEmployees.getString(3)
                ));
            } while (cursorEmployees.moveToNext());
        }
        cursorEmployees.close();
        //creting the adapter object
        adapter = new FeedackAdapter(this, R.layout.feedbacklist, employeeList, mDatabase);
        //adding the adapter to listview
        listViewEmployees.setAdapter(adapter);
    }
}