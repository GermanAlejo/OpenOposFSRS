package com.german.openoposfsrs;

import android.app.Application;
import com.german.openoposfsrs.db.AppDatabase;
import com.german.openoposfsrs.repository.ConfigRepository;
import com.german.openoposfsrs.repository.ConfigRepositoryImpl;
import timber.log.Timber;

public class OposApp extends Application {
    private static final String TAG = "OposApp";
    private AppDatabase db;
    private ConfigRepository repository;

    @Override
    public void onCreate() {
        super.onCreate();
        Timber.plant(new Timber.DebugTree());
        Timber.tag(TAG).i("Opos application started");


        if(db == null || !db.isOpen()) {
            Timber.tag(TAG).i("Initializing DB");
            db = AppDatabase.getInstance(this);
        } else {
            Timber.tag(TAG).i("DB Already initialized");
        }
        //Initialize REPO
        repository = new ConfigRepositoryImpl(db.configDao());
    }

    public ConfigRepository getRepository() {
        return this.repository;
    }


    @Override
    public void onTerminate() {
        super.onTerminate();
        Timber.tag(TAG).i("Terminating Opos App - Closing opos db");
        db.close();
    }
}
