package com.german.openoposfsrs.activity;

import android.content.Context;
import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.german.openoposfsrs.R;
import com.german.openoposfsrs.adapter.ClusterAdapter;
import com.german.openoposfsrs.adapter.TemaAdapter;
import com.german.openoposfsrs.utils.ActivityBinder;
import com.german.openoposfsrs.utils.LocaleHelper;
import com.german.openoposfsrs.utils.ViewModelFactory;
import com.german.openoposfsrs.viewModel.ConfigViewModel;
import timber.log.Timber;

import java.util.Locale;

import static android.view.View.GONE;
import static android.view.View.VISIBLE;

public class ConfigActivity extends AppCompatActivity {
    private static final String TAG = "ConfigActivity";
    private ConfigViewModel configViewModel;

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
        setContentView(R.layout.config_display);
        Timber.tag(TAG).i("Loading Configuration view");

        //Get Cluster container
        final ViewGroup clusterContainer = findViewById(R.id.cluster_list_container);
        //get recyclerlist
        final RecyclerView clusterList = findViewById(R.id.cluster_list);

        //Get subject elements container
        //final View placeholder = findViewById(R.id.placeholder_elem);
        //Get initial empty text
        final TextView emptyText = findViewById(R.id.empty_cluster_text);
        final TextView emptySubject;

        final ClusterAdapter clusterAdapter = new ClusterAdapter();
        final TemaAdapter temaAdapter = new TemaAdapter();

        //Get buttons
        final Button newClusterBtn = findViewById(R.id.new_cluster_btn);

        //Get binder
        final ActivityBinder binder = new ActivityBinder(this, this);

        //get View model
        configViewModel = new ViewModelProvider(this, ViewModelFactory.getViewModelFactoryInstance())
                .get(ConfigViewModel.class);

        //Set adapter config
        clusterList.setLayoutManager(new LinearLayoutManager(this));
        clusterList.setAdapter(clusterAdapter);

        //Btn listener events
        newClusterBtn.setOnClickListener(v -> configViewModel.createNewCluster("Nuevo Bloque"));

        //Load current temas
        configViewModel.getAllClusters().observe(this, items -> {
            //change visibility depending on whether we already have subjects
            if (items.isEmpty()) {
                emptyText.setVisibility(VISIBLE);
                clusterList.setVisibility(GONE);
            } else {
                emptyText.setVisibility(GONE);
                clusterList.setVisibility(VISIBLE);
                clusterAdapter.setItemsList(items);
            }
        });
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
