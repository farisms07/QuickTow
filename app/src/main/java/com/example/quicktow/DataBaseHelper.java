package com.example.quicktow;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabase.CursorFactory;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;

import static com.example.quicktow.LoginDataBaseAdapte.DATABASE;
import static com.example.quicktow.LoginDataBaseAdapte.DATABASE_RESPONSE;
import static com.example.quicktow.LoginDataBaseAdapte.DATABASE_STAFF;
import static com.example.quicktow.LoginDataBaseAdapte.DATABASE_STUDENT;
import static com.example.quicktow.LoginDataBaseAdapte.DATABASE_STUDENTSS;

public class DataBaseHelper extends SQLiteOpenHelper {

    public DataBaseHelper(Context context, String name, CursorFactory factory, int version) {
        super(context, name, factory, version);
    }

 
    @Override
    public void onCreate(SQLiteDatabase _db)

    {
        _db.execSQL(DATABASE_STAFF);
        _db.execSQL(DATABASE_STUDENT);
        _db.execSQL(DATABASE_STUDENTSS);

        _db.execSQL(DATABASE);
        _db.execSQL(DATABASE_RESPONSE);

    }

    // Called when there is a database version mismatch meaning that the version
    // of the database on disk needs to be upgraded to the current version.
    @Override
    public void onUpgrade(SQLiteDatabase _db, int _oldVersion, int _newVersion) {
        // Log the version upgrade.
        Log.w("TaskDBAdapter", "Upgrading from version " + _oldVersion + " to " + _newVersion + ", which will destroy all old data");


        // Upgrade the existing database to conform to the new version. Multiple
        // previous versions can be handled by comparing _oldVersion and _newVersion
        // values.
        // The simplest case is to drop the old table and create a new one.
        _db.execSQL("DROP TABLE IF EXISTS " + "TEMPLATE");
        // Create a new one.
        onCreate(_db);
    }


}
