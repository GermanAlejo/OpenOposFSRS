package com.german.openoposfsrs.activity;

import android.os.Bundle;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import com.german.openoposfsrs.R;
import com.german.openoposfsrs.utils.ActivityBinder;
import com.german.openoposfsrs.utils.ViewModelFactory;
import com.german.openoposfsrs.viewModel.ConfigViewModel;
import timber.log.Timber;

public class ConfigActivity extends AppCompatActivity {
    private static final String TAG = "ConfigActivity";
    private ConfigViewModel configViewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.temas_view);
        Timber.tag(TAG).i("Loading Configuration view");

        //Get binder
        ActivityBinder binder = new ActivityBinder(this, this);

        //get View model
        configViewModel = new ViewModelProvider(this, ViewModelFactory.getViewModelFactoryInstance())
                .get(ConfigViewModel.class);

        //TODO Include bloques holding temas
        //TODO Load current temas into UI

        //TODO if not temas, create 2 example ones as placeholder

        //TODO Load buttons to create/delete temas into UI

    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
    }


}
