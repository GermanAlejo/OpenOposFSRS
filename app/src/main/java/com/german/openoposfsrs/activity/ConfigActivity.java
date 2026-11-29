package com.german.openoposfsrs.activity;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import com.german.openoposfsrs.R;
import com.german.openoposfsrs.utils.ActivityBinder;
import com.german.openoposfsrs.utils.ViewModelFactory;
import com.german.openoposfsrs.viewModel.ConfigViewModel;
import timber.log.Timber;

import static android.view.View.VISIBLE;

public class ConfigActivity extends AppCompatActivity {
    private static final String TAG = "ConfigActivity";
    private ConfigViewModel configViewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.config_view);
        Timber.tag(TAG).i("Loading Configuration view");

        //Get layouts
        final ViewGroup subjectListContainer = findViewById(R.id.edit_text_container);

        //Get subject elements container
        final View placeholder1 = findViewById(R.id.placeholder_elem1);
        final View placeholder2 = findViewById(R.id.placeholder_elem2);
        final View placeholder3 = findViewById(R.id.placeholder_elem3);
        //Get initial empty text
        final TextView emptyText =  findViewById(R.id.empty_subject_text);
        subjectListContainer.removeView(placeholder1);
        subjectListContainer.removeView(placeholder2);
        subjectListContainer.removeView(placeholder3);

        //Get binder
        ActivityBinder binder = new ActivityBinder(this, this);

        //get View model
        configViewModel = new ViewModelProvider(this, ViewModelFactory.getViewModelFactoryInstance())
                .get(ConfigViewModel.class);


        //TODO change visibility depending on whether we already have subjects

        emptyText.setVisibility(VISIBLE);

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
