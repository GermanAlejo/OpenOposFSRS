package com.german.openoposfsrs.activity;

import android.os.Bundle;

import android.widget.Button;
import androidx.activity.EdgeToEdge;
import com.german.openoposfsrs.R;
import com.german.openoposfsrs.utils.ActivityBinder;
import timber.log.Timber;


public class MainActivity extends BaseActivity {
    private static final String TAG = "MainActivity";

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