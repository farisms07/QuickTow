package com.example.quicktow;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.example.quicktow.models.ServiceProvider;
import com.example.quicktow.models.ServiceRequest;
import com.example.quicktow.models.User;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "QuickTow.db";
    private static final int DATABASE_VERSION = 2;

    // Table Names
    public static final String TABLE_USERS = "users";
    public static final String TABLE_PROVIDERS = "service_providers";
    public static final String TABLE_REQUESTS = "service_requests";
    public static final String TABLE_RATINGS = "ratings";

    // Common column names
    public static final String COLUMN_ID = "id";
    public static final String COLUMN_NAME = "name";
    public static final String COLUMN_EMAIL = "email";
    public static final String COLUMN_PHONE = "phone";
    public static final String COLUMN_PASSWORD = "password";
    public static final String COLUMN_ROLE = "role";

    // Requests table columns
    public static final String COLUMN_REQ_ID = "requestId";
    public static final String COLUMN_USER_ID = "userId";
    public static final String COLUMN_LOCATION = "location";
    public static final String COLUMN_VEHICLE_TYPE = "vehicleType";
    public static final String COLUMN_VEHICLE_MODEL = "vehicleModel";
    public static final String COLUMN_ISSUE = "issue";
    public static final String COLUMN_STATUS = "status";
    public static final String COLUMN_PROVIDER_ID = "providerId";
    public static final String COLUMN_PAYMENT_STATUS = "paymentStatus";

    // Ratings table columns
    public static final String COLUMN_RATING_ID = "ratingId";
    public static final String COLUMN_RATING_VALUE = "ratingValue";
    public static final String COLUMN_FEEDBACK = "feedback";
    // Reuse COLUMN_PROVIDER_ID

    // Create Table Statements
    private static final String CREATE_TABLE_USERS = "CREATE TABLE " + TABLE_USERS + "("
            + COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + COLUMN_NAME + " TEXT,"
            + COLUMN_EMAIL + " TEXT UNIQUE,"
            + COLUMN_PHONE + " TEXT,"
            + COLUMN_PASSWORD + " TEXT,"
            + COLUMN_ROLE + " TEXT" + ")";

    private static final String CREATE_TABLE_PROVIDERS = "CREATE TABLE " + TABLE_PROVIDERS + "("
            + COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + COLUMN_NAME + " TEXT,"
            + COLUMN_EMAIL + " TEXT UNIQUE,"
            + COLUMN_PHONE + " TEXT,"
            + COLUMN_PASSWORD + " TEXT,"
            + COLUMN_ROLE + " TEXT" + ")";

    private static final String CREATE_TABLE_REQUESTS = "CREATE TABLE " + TABLE_REQUESTS + "("
            + COLUMN_REQ_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + COLUMN_USER_ID + " INTEGER,"
            + COLUMN_LOCATION + " TEXT,"
            + COLUMN_VEHICLE_TYPE + " TEXT,"
            + COLUMN_VEHICLE_MODEL + " TEXT,"
            + COLUMN_ISSUE + " TEXT,"
            + COLUMN_STATUS + " TEXT,"
            + COLUMN_PROVIDER_ID + " INTEGER,"
            + COLUMN_PAYMENT_STATUS + " TEXT" + ")";

    private static final String CREATE_TABLE_RATINGS = "CREATE TABLE " + TABLE_RATINGS + "("
            + COLUMN_RATING_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + COLUMN_PROVIDER_ID + " INTEGER,"
            + COLUMN_RATING_VALUE + " REAL,"
            + COLUMN_FEEDBACK + " TEXT" + ")";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(CREATE_TABLE_USERS);
        db.execSQL(CREATE_TABLE_PROVIDERS);
        db.execSQL(CREATE_TABLE_REQUESTS);
        db.execSQL(CREATE_TABLE_RATINGS);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USERS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_PROVIDERS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_REQUESTS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_RATINGS);
        onCreate(db);
    }

    // User operations
    public long registerUser(String name, String email, String phone, String password, String role) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_NAME, name);
        values.put(COLUMN_EMAIL, email);
        values.put(COLUMN_PHONE, phone);
        values.put(COLUMN_PASSWORD, password);
        values.put(COLUMN_ROLE, role);

        String table = role.equals("provider") ? TABLE_PROVIDERS : TABLE_USERS;
        return db.insert(table, null, values);
    }

    public boolean checkUser(String email, String password, String role) {
        SQLiteDatabase db = this.getReadableDatabase();
        String table = role.equals("provider") ? TABLE_PROVIDERS : TABLE_USERS;
        String selection = COLUMN_EMAIL + " = ?" + " AND " + COLUMN_PASSWORD + " = ?";
        String[] selectionArgs = {email, password};
        Cursor cursor = db.query(table, null, selection, selectionArgs, null, null, null);
        int count = cursor.getCount();
        cursor.close();
        return count > 0;
    }

    public Cursor getUserByEmail(String email, String role) {
        SQLiteDatabase db = this.getReadableDatabase();
        String table = role.equals("provider") ? TABLE_PROVIDERS : TABLE_USERS;
        return db.query(table, null, COLUMN_EMAIL + " = ?", new String[]{email}, null, null, null);
    }

    // Request operations
    public long addRequest(ServiceRequest request) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_USER_ID, request.userId);
        values.put(COLUMN_LOCATION, request.location);
        values.put(COLUMN_VEHICLE_TYPE, request.vehicleType);
        values.put(COLUMN_VEHICLE_MODEL, request.vehicleModel);
        values.put(COLUMN_ISSUE, request.issue);
        values.put(COLUMN_STATUS, request.status);
        values.put(COLUMN_PROVIDER_ID, request.providerId);
        values.put(COLUMN_PAYMENT_STATUS, request.paymentStatus);
        return db.insert(TABLE_REQUESTS, null, values);
    }

    public Cursor getAllRequests() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_REQUESTS, null);
    }
    
    public Cursor getRequestsByUser(String userId) {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.query(TABLE_REQUESTS, null, COLUMN_USER_ID + " = ?", new String[]{userId}, null, null, null);
    }

    public void updateRequestStatus(String requestId, String status, String providerId) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_STATUS, status);
        if (providerId != null) {
            values.put(COLUMN_PROVIDER_ID, providerId);
        }
        db.update(TABLE_REQUESTS, values, COLUMN_REQ_ID + " = ?", new String[]{requestId});
    }

    // Rating operations
    public long addRating(String providerId, float rating, String feedback) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_PROVIDER_ID, providerId);
        values.put(COLUMN_RATING_VALUE, rating);
        values.put(COLUMN_FEEDBACK, feedback);
        return db.insert(TABLE_RATINGS, null, values);
    }
}
