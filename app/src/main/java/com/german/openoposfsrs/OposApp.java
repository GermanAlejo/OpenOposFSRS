package com.german.openoposfsrs;

import android.app.Application;
import timber.log.Timber;

public class OposApp extends Application {
    private static final String TAG = "OposApp";

    @Override
    public void onCreate() {
        super.onCreate();
        Timber.plant(new Timber.DebugTree());
        Timber.tag(TAG).i("Opos application started");

        //TODO: Initialize DB
        //TODO: initialize REPO
    }


    @Override
    public void onTerminate() {
        super.onTerminate();
        Timber.tag(TAG).i("Terminating Opos App");

        //TODO: Close DB
    }
}
