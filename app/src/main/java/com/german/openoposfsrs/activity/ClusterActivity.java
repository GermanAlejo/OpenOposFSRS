package com.german.openoposfsrs.activity;

import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.german.openoposfsrs.R;
import com.german.openoposfsrs.adapter.TemaAdapter;
import com.german.openoposfsrs.utils.ActivityBinder;
import com.german.openoposfsrs.utils.LocaleHelper;
import com.german.openoposfsrs.utils.SimpleTextWatcher;
import com.german.openoposfsrs.utils.ViewModelFactory;
import com.german.openoposfsrs.viewModel.ClusterViewModel;
import timber.log.Timber;

import java.util.Locale;

import static android.view.View.GONE;
import static android.view.View.VISIBLE;

public class ClusterActivity extends AppCompatActivity {
    private static final String TAG = "ClusterActivity";
    private ClusterViewModel clusterViewModel;

    @Override
    protected void attachBaseContext(Context newBase) {
        String lang = newBase.getSharedPreferences("prefs", MODE_PRIVATE)
                .getString("language", Locale.getDefault().getLanguage());
        super.attachBaseContext(LocaleHelper.setLocale(newBase, lang));
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.cluster_edit);
        Timber.tag(TAG).i("Loading Cluster Create/Edit view");
        clusterViewModel = getClusterViewModel();

        //Get binder
        final ActivityBinder binder = new ActivityBinder(this, this);

        //Cluster Title
        final EditText title = findViewById(R.id.cluster_edit_title);
        //get recyclerlist
        final RecyclerView temasList = findViewById(R.id.cluster_temas_list);
        //temas list adapter
        final TemaAdapter temaAdapter = new TemaAdapter();
        //Get subject elements container
        //Get initial empty text
        final TextView emptyText = findViewById(R.id.empty_subject_text);
        //Get buttons
        final Button saveClusterBtn = findViewById(R.id.save_cluster_btn);
        final Button newTemaBtn = findViewById(R.id.new_tema_btn);
        final Button deleteClusterBtn = findViewById(R.id.delete_cluster_btn);


        //Listeners
        title.addTextChangedListener(new SimpleTextWatcher() {
            @Override
            public void afterTextChanged(Editable s) {
                clusterViewModel.setName(s.toString());
            }
        });

        deleteClusterBtn.setOnClickListener(v -> clusterViewModel.cancelEdit());
        saveClusterBtn.setOnClickListener(v -> clusterViewModel.saveCluster());
        //Finish and go back to previous view
        clusterViewModel.isDone().observe(this, isDone -> {
            if(isDone) {
                finish();
            }
        });

        //Listeners and handle list
        temasList.setLayoutManager(new LinearLayoutManager(this));
        temasList.setAdapter(temaAdapter);

        //TODO Load new view with new TemaBtn

        //Load current temas
        clusterViewModel.getDraftTemas().observe(this, temas -> {
            if (temas.isEmpty()) {
                emptyText.setVisibility(VISIBLE);
                temasList.setVisibility(GONE);
            } else {
                emptyText.setVisibility(GONE);
                temasList.setVisibility(VISIBLE);
            }
        });

    }



    @Override
    protected void onDestroy() {
        super.onDestroy();
    }

    /**
     * Method to create the VM with the values from previous UI
     * @return
     */
    private ClusterViewModel getClusterViewModel() {
        Timber.tag("Getting Cluster from config activity");
        long configId = getIntent().getLongExtra("configId", -1L);
        if(configId == -1) {
            Timber.tag("Error - Invalid uid");
            throw  new RuntimeException("Config invalid");
        }

        ViewModelFactory vmFactory = ViewModelFactory.getViewModelFactoryInstance();
        return new ViewModelProvider(this, vmFactory).get(ClusterViewModel.class);

    }

}
