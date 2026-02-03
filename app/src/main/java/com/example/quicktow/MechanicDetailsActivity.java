package com.example.quicktow;

import android.os.Bundle;
import android.view.MenuItem;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;

public class MechanicDetailsActivity extends AppCompatActivity {

    private ListView mechanicListView;
    private ArrayList<Mechanic> mechanicList;
    private MechanicListAdapter adapter;
    private LoginDataBaseAdapte loginDataBaseAdapte;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mechanic_details);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        mechanicListView = findViewById(R.id.mechaniclistview);
        mechanicList = new ArrayList<>();

        loginDataBaseAdapte = new LoginDataBaseAdapte(this);
        loginDataBaseAdapte = loginDataBaseAdapte.open();

        mechanicList = loginDataBaseAdapte.getAllMechanics();

        adapter = new MechanicListAdapter(this, mechanicList);
        mechanicListView.setAdapter(adapter);
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            onBackPressed();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        loginDataBaseAdapte.close();
    }
}
