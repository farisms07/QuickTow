package com.example.quicktow;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.media.Image;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

public class UserLoginnActivity extends AppCompatActivity {
    LoginDataBaseAdapte loginDataBaseAdapte;
    final static String DBB="database";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_loginn);

        TextView reg =  findViewById(R.id.forregbt);
        Button login =  findViewById(R.id.stdentloginbt);
        final EditText name = (EditText) findViewById(R.id.studentnamelogin);
        final EditText id = (EditText) findViewById(R.id.studentidlogin);

        loginDataBaseAdapte = new LoginDataBaseAdapte(this);
        loginDataBaseAdapte = loginDataBaseAdapte.open();

        reg.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent in = new Intent(UserLoginnActivity.this, UserRegActivity.class);
                startActivity(in);
            }
        });
        login.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                String names = name.getText().toString();
                String ids = id.getText().toString();

                String temp = loginDataBaseAdapte.getSinlgeEntry(names);

                if (ids.equals(temp)) {
                    Toast.makeText(getApplicationContext(), "Login Sucess", Toast.LENGTH_SHORT).show();
                    Intent in = new Intent(UserLoginnActivity.this, UserDashboardActivity.class);
                    in.putExtra("name", names);
                    in.putExtra("id", ids);
                    in.putExtra(DBB,names);
                    startActivity(in);
                } else {
                    Toast.makeText(getApplicationContext(), "Login Failed", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}