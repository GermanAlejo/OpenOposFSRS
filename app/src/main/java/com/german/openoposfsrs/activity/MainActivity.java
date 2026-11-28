package com.german.openoposfsrs.activity;

import android.os.Bundle;

import android.widget.Button;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import com.german.openoposfsrs.R;
import com.german.openoposfsrs.utils.ActivityBinder;
import com.german.openoposfsrs.viewModel.ConfigViewModel;
import com.german.openoposfsrs.viewModel.MainViewModel;

public class MainActivity extends AppCompatActivity {
    private static final String TAG = "MainActivity";
    private MainViewModel mainViewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        //Get binder
        ActivityBinder binder = new ActivityBinder(this, this);

        //get viewModel
        mainViewModel = new MainViewModel();

        //Btn to next view
        final Button toTemasButton = findViewById(R.id.new_temas_btn);

        //Open new view when btn is tap
        binder.openNewViewListener(toTemasButton, ConfigActivity.class, null, null);
    }
}