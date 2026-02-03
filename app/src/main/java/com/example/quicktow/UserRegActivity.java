package com.example.quicktow;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

public class UserRegActivity extends AppCompatActivity {
    LoginDataBaseAdapte loginDataBaseAdapte;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_reg);



        Button bt =  findViewById(R.id.sturegbt);
        final EditText name = (EditText) findViewById(R.id.studentnameedt);
        final EditText id = (EditText) findViewById(R.id.studentid);
        final EditText dept = (EditText) findViewById(R.id.passwordedt);
        final EditText mail = (EditText) findViewById(R.id.mailedt);
        final EditText number = (EditText) findViewById(R.id.numberedt);
        final EditText address = (EditText) findViewById(R.id.addressedt);
        final EditText pnumber = (EditText) findViewById(R.id.parentnumberedt);

        loginDataBaseAdapte = new LoginDataBaseAdapte(this);
        loginDataBaseAdapte = loginDataBaseAdapte.open();


        bt.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                String names = name.getText().toString();
                String ids = id.getText().toString();
                String depts = dept.getText().toString();
                String mails = mail.getText().toString();
                String numbers = number.getText().toString();
                String addr = address.getText().toString();
                String pnum = pnumber.getText().toString();


                if ((names.equals("")) || (ids.equals("")) || (depts.equals("")) || (mails.equals("")) || (numbers.equals("")) || (addr.equals(""))) {
                    Toast.makeText(getApplicationContext(), "Field Vagent", Toast.LENGTH_SHORT).show();
                } else {
                    loginDataBaseAdapte.insertFarmerStudent(names, ids,  mails,depts, numbers, addr,pnum);
                    Toast.makeText(getApplicationContext(), "Register Sucess", Toast.LENGTH_SHORT).show();
                    Intent in = new Intent(UserRegActivity.this, UserLoginnActivity.class);
                    startActivity(in);
                }


            }
        });



    }
}