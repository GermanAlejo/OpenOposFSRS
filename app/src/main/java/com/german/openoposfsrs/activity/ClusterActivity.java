package com.german.openoposfsrs.activity;

import android.os.Bundle;
import android.text.Editable;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.activity.EdgeToEdge;
import androidx.annotation.Nullable;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.german.openoposfsrs.R;
import com.german.openoposfsrs.adapter.TemaAdapter;
import com.german.openoposfsrs.dialogFragment.TemaDialogFragment;
import com.german.openoposfsrs.utils.ActivityBinder;
import com.german.openoposfsrs.utils.SimpleTextWatcher;
import com.german.openoposfsrs.utils.ViewModelFactory;
import com.german.openoposfsrs.viewModel.ClusterViewModel;
import timber.log.Timber;

import static android.view.View.GONE;
import static android.view.View.VISIBLE;
import static com.german.openoposfsrs.utils.ActivityConstants.TEMA_DIALOG_TAG;

public class ClusterActivity extends BaseActivity {
    private static final String TAG = "ClusterActivity";
    private ClusterViewModel clusterViewModel;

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
        clusterViewModel.getDraftName().observe(this, nameText -> {
            if(nameText == null) {
                return;
            }
            if(!nameText.equals(title.getText().toString())) {
                title.setText(nameText);
                title.setSelection(nameText.length());
            }
        });

        title.addTextChangedListener(new SimpleTextWatcher() {
            @Override
            public void afterTextChanged(Editable s) {
                clusterViewModel.setName(s.toString());
            }
        });

        //Load new view with new TemaBtn
        newTemaBtn.setOnClickListener(v -> openTemaDialog(null));
        deleteClusterBtn.setOnClickListener(v -> clusterViewModel.cancelEdit());
        saveClusterBtn.setOnClickListener(v -> {
            if(title.getText().toString().trim().isEmpty()) {
                title.setError(getString(R.string.title_required));
                return;
            }
            title.setError(null);
            clusterViewModel.saveCluster();
        });

        //observe error
        //clusterViewModel.getTitleError().observe(this, title::setError);

        //Finish and go back to previous view
        clusterViewModel.isDone().observe(this, isDone -> {
            if(isDone) {
                finish();
            }
        });

        //Listeners and handle list
        temasList.setLayoutManager(new LinearLayoutManager(this));
        temasList.setAdapter(temaAdapter);

        //Load current temas
        clusterViewModel.getDraftTemas().observe(this, temas -> {
            if (temas == null || temas.isEmpty()) {
                emptyText.setVisibility(VISIBLE);
                temasList.setVisibility(GONE);
            } else {
                emptyText.setVisibility(GONE);
                temasList.setVisibility(VISIBLE);
                temaAdapter.submitList(temas);
            }
        });

    }


    @Override
    protected void onDestroy() {
        super.onDestroy();
    }

    /**
     * Method to create the VM with the values from previous UI
     *
     * @return the clusterVM from the factory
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

    /**
     * Function to open the modal with the tema edit
     *
     * @param temaId id of the tema to edit, null if new tema
     */
    private void openTemaDialog(@Nullable Long temaId) {
        if (getSupportFragmentManager().findFragmentByTag(TEMA_DIALOG_TAG) != null) return;   // ignore double taps
        TemaDialogFragment.newInstance(temaId).show(getSupportFragmentManager(), TEMA_DIALOG_TAG);
    }

}
