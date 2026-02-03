package com.example.quicktow;

import android.content.Context;
import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.List;


public class OneClassUserAdapter extends ArrayAdapter<OneClassUser> {

    Context mCtx;
    int listLayoutRes;
    List<OneClassUser> employeeListt;
    SQLiteDatabase mDatabase;
    TextView oneview, twoview, threeview, fourview,fiveview;
    Button bt;
    TextView roll,name;


    public OneClassUserAdapter(@NonNull Context context, int resource, List<OneClassUser> employeeList, SQLiteDatabase mDatabase) {
        super(context, resource, employeeList);
        this.mCtx = context;
        this.listLayoutRes = resource;
        this.employeeListt = employeeList;
        this.mDatabase = mDatabase;
    }

    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        LayoutInflater inflater = LayoutInflater.from(mCtx);
        View view = inflater.inflate(listLayoutRes, null);

        final OneClassUser employee = employeeListt.get(position);

        oneview = view.findViewById(R.id.usstunaveview);
        twoview = view.findViewById(R.id.usstuidview);
        threeview = view.findViewById(R.id.usstudateview);
        fourview = view.findViewById(R.id.ussturequestview);
        fiveview = view.findViewById(R.id.stupkdfujgnumview);

        bt = view.findViewById(R.id.usstuselectbt);

        oneview.setText(employee.getOnone());
        twoview.setText(employee.getOntwo());
        threeview.setText(employee.getOnthree());
        fourview.setText(employee.getOnfour());
        fiveview.setText(employee.getOnfive());

        bt.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String txt1= oneview.getText().toString();
                String txt2 = twoview.getText().toString();
                String txt3 = threeview.getText().toString();
                String txt4 = fourview.getText().toString();
                String txt5 = fiveview.getText().toString();

                Intent in = new Intent(mCtx,ElecResponseActivity.class);
                in.putExtra("1", txt1);
                in.putExtra("2",txt2);
                in.putExtra("3",txt3);
                in.putExtra("4",txt4);
                in.putExtra("5",txt5);
                mCtx.startActivity(in);
            }
        });

        return view;

    }
}
