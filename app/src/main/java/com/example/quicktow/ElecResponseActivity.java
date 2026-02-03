package com.example.quicktow;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.telephony.SmsManager;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class ElecResponseActivity extends AppCompatActivity {


    TextView oneview, twoview, threeview, fourview, fiveview;
    Button bt;
    EditText cost, others;
    String one, two, three, four, five;
    SQLiteDatabase mDatabase;
    public static final String DATABASE_NAMEUP = "mypackageupdatedatabase";
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_elec_response);
        mDatabase = openOrCreateDatabase(DATABASE_NAMEUP, MODE_PRIVATE, null);


        Intent in = getIntent();
        Bundle bun = in.getExtras();
        one = bun.getString("1");
        two = bun.getString("2");
        three = bun.getString("3");
        four = bun.getString("4");
        five = bun.getString("5");

        oneview = findViewById(R.id.resusstunaveview);
        twoview = findViewById(R.id.resusstuidview);
        threeview = findViewById(R.id.resusstudateview);
        fourview = findViewById(R.id.resussturequestview);
        fiveview = findViewById(R.id.resstupkdfujgnumview);

        bt = findViewById(R.id.resuploadbt);
        cost = findViewById(R.id.costofwork);
        others = findViewById(R.id.resothers);


        bt.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                String scost = cost.getText().toString();
                String sothr = others.getText().toString();
                updatemethod();

                String content = "User Location is :"+five;

                if (scost.equals("") || (sothr.equals(""))) {
                    Toast.makeText(getApplicationContext(), "Field empty", Toast.LENGTH_LONG).show();
                } else {
                    String insertSQL = "INSERT INTO ElecResDB \n" +
                            "(one,two,three,four,five,cost,others)\n" +
                            "VALUES \n" +
                            "(?,?,?,?,?,?,?);";

//                    try{
//
//                        SmsManager sms = SmsManager.getDefault();
//                        sms.sendTextMessage(four,null,content,null,null);
//                    }catch (Exception e){
//                        Toast.makeText(getApplicationContext(),e.getMessage().toString(),Toast.LENGTH_LONG).show();
//                    }

                    mDatabase.execSQL(insertSQL, new String[]{one, two, three, four, five,scost,sothr});
                    Toast.makeText(ElecResponseActivity.this, "Request Send Successfully", Toast.LENGTH_SHORT).show();
                    Intent in = new Intent(ElecResponseActivity.this, ElecDashboardActivity.class);
                    startActivity(in);
                }


            }
        });
    }

        private void updatemethod() {
            mDatabase.execSQL(
                    "CREATE TABLE IF NOT EXISTS ElecResDB (\n" + "     one varchar(200) NOT NULL," + "    two varchar(200) NOT NULL\n," +
                            "    three varchar(200) NOT NULL\n," + "    four varchar(200) NOT NULL\n," +
                            "    five varchar(200) NOT NULL\n," + "    cost varchar(200) NOT NULL\n," +
                            "    others varchar(200) NOT NULL\n" + ");");

    }
}