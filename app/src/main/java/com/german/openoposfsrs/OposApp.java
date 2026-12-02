package com.german.openoposfsrs;

import android.app.Application;
import android.content.Context;
import android.os.StrictMode;
import com.german.openoposfsrs.db.AppDatabase;
import com.german.openoposfsrs.repository.ConfigRepository;
import com.german.openoposfsrs.repository.ConfigRepositoryImpl;
import com.german.openoposfsrs.utils.LocaleHelper;
import timber.log.Timber;

import java.util.Locale;

public class OposApp extends Application {
    private static final String TAG = "OposApp";
    private static OposApp INSTANCE;
    private AppDatabase db;
    private ConfigRepository repository;

    @Override
    public void onCreate() {
        super.onCreate();
        if(BuildConfig.DEBUG) {
            Timber.plant();
        }
        Timber.tag(TAG).i("Opos application started");
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder()
                .detectDiskReads().detectDiskWrites().penaltyLog().build());

        if (db == null || !db.isOpen()) {
            Timber.tag(TAG).i("Initializing DB");
            db = AppDatabase.getInstance(this);
        } else {
            Timber.tag(TAG).i("DB Already initialized");
        }
        //Initialize REPO
        repository = new ConfigRepositoryImpl(db.configDao(), db.clusterDao(), db.temaDao());
    }

    public ConfigRepository getRepository() {
        return this.repository;
    }

    @Override
    protected void attachBaseContext(Context base) {
        super.attachBaseContext(LocaleHelper.setLocale(base, base.getSharedPreferences("prefs", MODE_PRIVATE)
                .getString("language", Locale.getDefault().getLanguage())
        ));
    }

    @Override
    public void onTerminate() {
        super.onTerminate();
        Timber.tag(TAG).i("Terminating Opos App - Closing opos db");
        db.close();
    }

    public static OposApp getInstance() {
        return INSTANCE;
    }
}
