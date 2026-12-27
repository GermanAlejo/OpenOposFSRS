package com.german.openoposfsrs.activity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.activity.EdgeToEdge;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.german.openoposfsrs.R;
import com.german.openoposfsrs.adapter.ClusterAdapter;
import com.german.openoposfsrs.entity.ClusterEntity;
import com.german.openoposfsrs.utils.ActivityBinder;
import com.german.openoposfsrs.utils.Listeners;
import com.german.openoposfsrs.utils.ViewModelFactory;
import com.german.openoposfsrs.viewModel.ConfigViewModel;
import timber.log.Timber;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

import static android.view.View.GONE;
import static android.view.View.VISIBLE;
import static com.german.openoposfsrs.utils.ActivityConstants.CLUSTER_ID_KEY;
import static com.german.openoposfsrs.utils.ActivityConstants.CONFIG_ID_KEY;

public class ConfigActivity extends BaseActivity implements Listeners.ClusterListener {
    private static final String TAG = "ConfigActivity";
    private ConfigViewModel configViewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.config_display);
        Timber.tag(TAG).i("Loading Configuration view");

        //Get Cluster container
        //get recyclerlist
        final RecyclerView clusterList = findViewById(R.id.cluster_list);

        //Get subject elements container
        //Get initial empty text
        final TextView emptyText = findViewById(R.id.empty_cluster_text);

        final ClusterAdapter clusterAdapter = new ClusterAdapter(this);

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
        //Event to create new empty cluster
        binder.openNewViewListener(newClusterBtn, ClusterActivity.class, null, setClusterActivityUI());

        //Load current temas
        configViewModel.getAllClusters().observe(this, items -> {
            if (items == null) {
                Timber.tag(TAG).w("Repo has not laoded yet");
                return;
            }
            //change visibility depending on whether we already have subjects
            if (items.isEmpty()) {
                emptyText.setVisibility(VISIBLE);
                clusterList.setVisibility(GONE);
            } else {
                emptyText.setVisibility(GONE);
                clusterList.setVisibility(VISIBLE);
                clusterAdapter.submitList(items);
            }
        });
        //TODO Include bloques holding temas
        //TODO Load current temas into UI

        //TODO if not temas, create 2 example ones as placeholder

        //TODO Load buttons to create/delete temas into UI

    }

    @Override
    protected void onResume() {
        super.onResume();
        //update live data
        configViewModel.updateLiveData();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
    }

    @Override
    public void onClusterClicked(ClusterEntity cluster) {
        Intent i = new Intent(this, ClusterActivity.class);
        i.putExtra(CONFIG_ID_KEY, configViewModel.getCurrentConfig().getUid());
        i.putExtra(CLUSTER_ID_KEY, cluster.getUid());
        startActivity(i);
    }

    /**
     * Set map with values for the cluster edit/new UI
     *
     * @return
     */
    private Map<String, Supplier<Serializable>> setClusterActivityUI() {
        Map<String, Supplier<Serializable>> valueMap = new HashMap<>();
        valueMap.put(CONFIG_ID_KEY, () -> configViewModel.getCurrentConfig().getUid());
        return valueMap;
    }
}
