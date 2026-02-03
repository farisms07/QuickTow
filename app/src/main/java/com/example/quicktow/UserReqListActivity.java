package com.example.quicktow;

import androidx.appcompat.app.AppCompatActivity;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.ListView;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.List;

public class UserReqListActivity extends AppCompatActivity {
    public static final String DATABASE_NAME = "UserRequest.db";
    List<OneClassUser> employeeList;
    SQLiteDatabase mDatabase;
    ListView listViewEmployees;
    OneClassUserAdapter adapter;
    LoginDataBaseAdapte loginDataBaseAdapte;
    TextView name, mail, num;
    String names,mails,nums;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_req_list);


        listViewEmployees = (ListView) findViewById(R.id.userreqlistview);
        employeeList = new ArrayList<>();
        //opening the database
        mDatabase = openOrCreateDatabase(DATABASE_NAME, MODE_PRIVATE, null);
        createTable();
        //this method will display the employees in the list
        showEmployeesFromDatabase();
    }

    private void createTable() {
        mDatabase.execSQL(
                "CREATE TABLE IF NOT EXISTS UserRequestDB (" +
                        "id INTEGER NOT NULL CONSTRAINT user_requests_pk PRIMARY KEY AUTOINCREMENT, " +
                        "userName VARCHAR(200) NOT NULL, " +
                        "complaintTitle VARCHAR(200) NOT NULL, " +
                        "complaintDescription TEXT, " +
                        "contactNumber VARCHAR(200) NOT NULL, " +
                        "location VARCHAR(200) NOT NULL, " +
                        "mechanicName VARCHAR(200), " +
                        "estimatedCost VARCHAR(200), " +
                        "additionalNotes TEXT, " +
                        "status VARCHAR(200) NOT NULL);"
        );
    }

    private void showEmployeesFromDatabase() {
        Cursor cursorEmployees = mDatabase.rawQuery("SELECT * FROM UserRequestDB", null);
        //if the cursor has some data
        if (cursorEmployees.moveToFirst()) {
            //looping through all the records
            do {
                //pushing each record in the employee list
                employeeList.add(new OneClassUser(
                        cursorEmployees.getString(0),
                        cursorEmployees.getString(1),
                        cursorEmployees.getString(2),
                        cursorEmployees.getString(3),
                        cursorEmployees.getString(4)
                ));
            } while (cursorEmployees.moveToNext());
        }
        cursorEmployees.close();
        //creting the adapter object
        adapter = new OneClassUserAdapter(this, R.layout.userreqlist, employeeList, mDatabase);
        //adding the adapter to listview
        listViewEmployees.setAdapter(adapter);


    }
}