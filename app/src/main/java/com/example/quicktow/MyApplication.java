package com.example.quicktow;

import android.app.Application;

public class MyApplication extends Application {
    @Override
    public void onCreate() {
        super.onCreate();
        // Firebase initialization removed as project is migrating to SQLite
    }
}
