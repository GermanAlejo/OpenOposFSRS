package com.german.openoposfsrs.activity;

import android.content.Context;
import android.os.Bundle;

import android.widget.Button;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import com.german.openoposfsrs.R;
import com.german.openoposfsrs.utils.ActivityBinder;
import com.german.openoposfsrs.utils.LocaleHelper;
import timber.log.Timber;

import java.util.Locale;

public class MainActivity extends AppCompatActivity {
    private static final String TAG = "MainActivity";

    @Override
    protected void attachBaseContext(Context newBase) {
        // Read saved language (e.g. from SharedPreferences)
        String lang = newBase.getSharedPreferences("prefs", MODE_PRIVATE)
                .getString("language", Locale.getDefault().getLanguage());
        super.attachBaseContext(LocaleHelper.setLocale(newBase, lang));
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        Timber.tag(TAG).i("Creating main View");

        //Get binder
        ActivityBinder binder = new ActivityBinder(this, this);

        //Btn to next view
        final Button openConfigBtn = findViewById(R.id.view_config_btn);

        //Open new view when btn is tap
        binder.openNewViewListener(openConfigBtn, ConfigActivity.class, null, null);
    }
}