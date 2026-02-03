package com.example.quicktow;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

public class ElecDashboardActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_elec_dashboard);

        Button nnew  = findViewById(R.id.elecnnewreqbt);
        Button user  =findViewById(R.id.userviewbt);


        nnew.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent in = new Intent(ElecDashboardActivity.this,ElectNewReqActivity.class);
                startActivity(in);
            }
        });

        user.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent in = new Intent(ElecDashboardActivity.this,UserReqListActivity.class);
                startActivity(in);

            }
        });


    }
}