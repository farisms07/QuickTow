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


public class FeedackAdapter extends ArrayAdapter<Feeback> {

    Context mCtx;
    int listLayoutRes;
    List<Feeback> employeeListt;
    SQLiteDatabase mDatabase;
    TextView oneview, twoview, threeview, fourview,fiveview;
    Button bt;
    TextView roll,name;


    public FeedackAdapter(@NonNull Context context, int resource, List<Feeback> employeeList, SQLiteDatabase mDatabase) {
        super(context, resource, employeeList);
        this.mCtx = context;
        this.listLayoutRes = resource;
        this.employeeListt = employeeList;
        this.mDatabase = mDatabase;
    }

    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        LayoutInflater inflater = LayoutInflater.from(mCtx);
        View view = inflater.inflate(listLayoutRes, null);

        final Feeback employee = employeeListt.get(position);

        oneview = view.findViewById(R.id.festunaveview);
        twoview = view.findViewById(R.id.festudateview);
        threeview = view.findViewById(R.id.festurequestview);
        fourview = view.findViewById(R.id.festupnumview);

        oneview.setText(employee.getOnone());
        twoview.setText(employee.getOntwo());
        threeview.setText(employee.getOnthree());
        fourview.setText(employee.getOnfour());


        return view;

    }
}
