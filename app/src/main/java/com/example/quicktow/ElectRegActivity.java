package com.example.quicktow;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ElectRegActivity extends AppCompatActivity {
    LoginDataBaseAdapte loginDataBaseAdapte;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_elect_reg);



        Button bt = (Button) findViewById(R.id.esturegbt);
        final EditText name = (EditText) findViewById(R.id.estudentnameedt);
        final EditText id = (EditText) findViewById(R.id.estudentid);
        final EditText dept = (EditText) findViewById(R.id.epasswordedt);
        final EditText mail = (EditText) findViewById(R.id.eemailedt);
        final EditText number = (EditText) findViewById(R.id.enumberedt);
        final EditText address = (EditText) findViewById(R.id.eaddressedt);
        final EditText pnumber = (EditText) findViewById(R.id.eparentnumberedt);
        final EditText shopname = (EditText) findViewById(R.id.eshopnameedt);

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
                String shop = shopname.getText().toString();


                if ((names.equals("")) || (ids.equals("")) || (depts.equals("")) || (mails.equals("")) || (numbers.equals("")) || (addr.equals("")) || (shop.equals(""))) {
                    Toast.makeText(getApplicationContext(), "Field Vagent", Toast.LENGTH_SHORT).show();
                } else {
                    loginDataBaseAdapte.insertFarmerElec(names, ids,  mails,depts, numbers, addr,pnum, shop);
                    Toast.makeText(getApplicationContext(), "Register Sucess", Toast.LENGTH_SHORT).show();
                    Intent in = new Intent(ElectRegActivity.this, ElecLoginActivity.class);
                    startActivity(in);
                }


            }
        });



    }
}
