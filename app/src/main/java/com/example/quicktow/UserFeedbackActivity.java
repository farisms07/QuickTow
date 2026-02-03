package com.example.quicktow;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class UserFeedbackActivity extends AppCompatActivity {
    SQLiteDatabase mDatabase;
    public static final String DATABASE_NAMEUP = "mypackageupdatedatabase";
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_feedback);

        EditText name = findViewById(R.id.elecnamefeed);
        EditText cnum = findViewById(R.id.elecnumfeed);
        EditText about = findViewById(R.id.aboutservice);
        EditText othrs = findViewById(R.id.others);
        Button upload = findViewById(R.id.feeduploadbt);
        mDatabase = openOrCreateDatabase(DATABASE_NAMEUP, MODE_PRIVATE, null);


        upload.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                updatemethod();

                String sname = name.getText().toString();
                String scnum = cnum.getText().toString();
                String sabt = about.getText().toString();
                String sothr = othrs.getText().toString();

                if (sname.equals("") || (scnum.equals("") || (sabt.equals("") || (sothr.equals(""))))) {
                    Toast.makeText(getApplicationContext(), "Field Empty", Toast.LENGTH_LONG).show();
                } else {
                    String insertSQL = "INSERT INTO UserFeedBackDB \n" +
                            "(name,cnum,about,others)\n" +
                            "VALUES \n" +
                            "(?,?,?,?);";
                    mDatabase.execSQL(insertSQL, new String[]{sname, scnum, sabt, sothr});


                    Toast.makeText(UserFeedbackActivity.this, "Feedack Send Successfully", Toast.LENGTH_SHORT).show();
                    Intent in = new Intent(UserFeedbackActivity.this, UserDashboardActivity.class);
                    startActivity(in);

                }


            }
        });
    }


        private void updatemethod() {
            mDatabase.execSQL(
                    "CREATE TABLE IF NOT EXISTS UserFeedBackDB (\n" + "     name varchar(200) NOT NULL," + "    cnum varchar(200) NOT NULL\n," +
                           "    about varchar(200) NOT NULL\n," + "    others varchar(200) NOT NULL\n" + ");");

    }
}