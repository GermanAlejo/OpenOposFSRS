package com.german.openoposfsrs.activity;

import android.os.Bundle;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import com.german.openoposfsrs.R;
import com.german.openoposfsrs.viewModel.ConfigViewModel;

public class ConfigActivity extends AppCompatActivity {
    private static final String TAG = "ConfigActivity";
    private ConfigViewModel configViewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.temas_view);
    }
}
