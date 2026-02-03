package com.example.quicktow;

import android.content.Context;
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


public class OneClassElecResAdapter extends ArrayAdapter<OneClassElecRes> {

    Context mCtx;
    int listLayoutRes;
    List<OneClassElecRes> employeeListt;
    SQLiteDatabase mDatabase;
    TextView oneview, twoview, threeview, fourview,fiveview,sixview,sevenview;
    Button bt;
    TextView roll,name;


    public OneClassElecResAdapter(@NonNull Context context, int resource, List<OneClassElecRes> employeeList, SQLiteDatabase mDatabase) {
        super(context, resource, employeeList);
        this.mCtx = context;
        this.listLayoutRes = resource;
        this.employeeListt = employeeList;
        this.mDatabase = mDatabase;
    }

    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        LayoutInflater inflater = LayoutInflater.from(mCtx);
        View view = inflater.inflate(listLayoutRes, null);

        final OneClassElecRes employee = employeeListt.get(position);

        oneview = view.findViewById(R.id.resusstunaveview);
        twoview = view.findViewById(R.id.resusstuidview);
        threeview = view.findViewById(R.id.resusstudateview);
        fourview = view.findViewById(R.id.resussturequestview);
        fiveview = view.findViewById(R.id.resstupkdfujgnumview);
        sixview = view.findViewById(R.id.responsecost);
        sevenview = view.findViewById(R.id.responseothers);


        oneview.setText(employee.getOnone());
        twoview.setText(employee.getOntwo());
        threeview.setText(employee.getOnthree());
        fourview.setText(employee.getOnfour());
        fiveview.setText(employee.getOnfive());
        sixview.setText(employee.getOnsix());
        sevenview.setText(employee.getOnsix());

        return view;

    }
}
