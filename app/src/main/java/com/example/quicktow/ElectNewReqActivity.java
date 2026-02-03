package com.example.quicktow;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class ElectNewReqActivity extends AppCompatActivity {
    SQLiteDatabase mDatabase;
    public static final String DATABASE_NAMEUP = "mypackageupdatedatabase";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_elect_new_req);
        mDatabase = openOrCreateDatabase(DATABASE_NAMEUP, MODE_PRIVATE, null);

        EditText ename = findViewById(R.id.enstudentnameedt);
        EditText spec = findViewById(R.id.eneemailedt);
        EditText cnum = findViewById(R.id.ennumberedt);
        EditText anum = findViewById(R.id.enparentnumberedt);
        EditText addr = findViewById(R.id.enaddressedt);
        Button bt = findViewById(R.id.uploadbt);


        bt.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                updatemethod();

                String sename = ename.getText().toString();
                String sspec = spec.getText().toString();
                String scnum = cnum.getText().toString();
                String sanum = anum.getText().toString();
                String saddr = addr.getText().toString();

                if (sename.equals("") || (sspec.equals("") || (scnum.equals("") || (sanum.equals("") || (saddr.equals("")))))) {
                    Toast.makeText(getApplicationContext(), "Field Empty", Toast.LENGTH_LONG).show();
                } else {
                    String insertSQL = "INSERT INTO RequestDB \n" +
                            "(name,id,date,request,pnum)\n" +
                            "VALUES \n" +
                            "(?,?,?,?,?);";
                    mDatabase.execSQL(insertSQL, new String[]{sename, sspec, scnum, sanum, saddr});

                    Intent in = new Intent(ElectNewReqActivity.this,ElecDashboardActivity.class);
                    startActivity(in);
                    Toast.makeText(ElectNewReqActivity.this, "Request Send Successfully", Toast.LENGTH_SHORT).show();
                }


            }
        });
    }

    private void updatemethod() {
        mDatabase.execSQL(
                "CREATE TABLE IF NOT EXISTS RequestDB (\n" + "     name varchar(200) NOT NULL," + "    id varchar(200) NOT NULL\n," +
                        "    date varchar(200) NOT NULL\n," + "    request varchar(200) NOT NULL\n," + "    pnum varchar(200) NOT NULL\n" + ");");

    }
}