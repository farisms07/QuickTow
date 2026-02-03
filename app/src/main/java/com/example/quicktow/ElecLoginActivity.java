package com.example.quicktow;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class ElecLoginActivity extends AppCompatActivity {
    LoginDataBaseAdapte loginDataBaseAdapte;
    final static String DBB="database";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_elec_login);

        EditText name =   findViewById(R.id.elecname);
        EditText ids  =  findViewById(R.id.elecpass);
        Button login = findViewById(R.id.elecloginbt);
        TextView reg = findViewById(R.id.elecregbt);

        loginDataBaseAdapte = new LoginDataBaseAdapte(this);
        loginDataBaseAdapte = loginDataBaseAdapte.open();

        reg.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent in = new Intent(ElecLoginActivity.this, ElectRegActivity.class);
                startActivity(in);
            }
        });
        login.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                String names = name.getText().toString();
                String idss = ids.getText().toString();
                String temp = loginDataBaseAdapte.getSinlgeEntryele(names);

                if (idss.equals(temp)) {
                    Toast.makeText(getApplicationContext(), "Login Sucess", Toast.LENGTH_SHORT).show();
                    Intent in = new Intent(ElecLoginActivity.this, ElecDashboardActivity.class);
                    in.putExtra("name", names);
                    in.putExtra("id", idss);
                    in.putExtra(DBB,names);
                    startActivity(in);
                } else {
                    Toast.makeText(getApplicationContext(), "Login Failed", Toast.LENGTH_SHORT).show();
                }
            }
        });

    }
}