package com.german.openoposfsrs.activity;

import android.os.Bundle;

import android.widget.Button;
import androidx.activity.EdgeToEdge;
import androidx.lifecycle.ViewModelProvider;
import com.german.openoposfsrs.R;
import com.german.openoposfsrs.utils.ActivityBinder;
import com.german.openoposfsrs.utils.ViewModelFactory;
import com.german.openoposfsrs.viewModel.MainViewModel;
import timber.log.Timber;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

import static com.german.openoposfsrs.utils.ActivityConstants.CONFIG_ID_KEY;


public class MainActivity extends BaseActivity {
    private static final String TAG = "MainActivity";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        Timber.tag(TAG).i("Creating main View");

        //get View model
        MainViewModel mainViewModel = new ViewModelProvider(this, ViewModelFactory.getViewModelFactoryInstance())
                .get(MainViewModel.class);

        //Get binder
        ActivityBinder binder = new ActivityBinder(this, this);

        //Btn to next view
        final Button openConfigBtn = findViewById(R.id.view_config_btn);

        //Prepare map with valuesç
        Map<String, Supplier<Serializable>> values = new HashMap<>();
        values.put(CONFIG_ID_KEY, () -> mainViewModel.getConfig().getValue().getUid());

        //Open new view when btn is tap
        binder.openNewViewListener(openConfigBtn, ConfigActivity.class, null, values);

        //Disable button until config exits & add listener to enable
        openConfigBtn.setEnabled(false);
        mainViewModel.getConfig().observe(this, config -> {
            if (config == null) {
                Timber.tag(TAG).w("Config not loaded yet");
                return;
            }
            openConfigBtn.setEnabled(true);
        });
    }
}