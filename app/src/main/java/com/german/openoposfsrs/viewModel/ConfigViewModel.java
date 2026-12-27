package com.german.openoposfsrs.viewModel;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.german.openoposfsrs.entity.ClusterEntity;
import com.german.openoposfsrs.entity.ClusterWithTemas;
import com.german.openoposfsrs.entity.OposConfigEntity;
import com.german.openoposfsrs.repository.ConfigRepository;
import timber.log.Timber;

import java.util.ArrayList;
import java.util.List;

public class ConfigViewModel extends ViewModel {
    private static final String TAG = "ConfigViewModel";
    private final ConfigRepository configRepository;
    private OposConfigEntity config;
    //Live data
    private final MutableLiveData<List<ClusterWithTemas>> allClusters = new MutableLiveData<>();

    public ConfigViewModel(ConfigRepository configRepository) {
        this.configRepository = configRepository;
        configRepository.loadInitial(loaded -> {
            Timber.tag(TAG).i("Loading config from repo");
            config = loaded;
            //Initial data
            initializeDisplayData();
        });
    }

    private void initializeDisplayData() {
        Timber.tag(TAG).i("Initializing display data");
        configRepository.findAllItemsByConfigId(config.getUid(), allClusters::postValue);
    }

    public MutableLiveData<List<ClusterWithTemas>> getAllClusters() {
        return allClusters;
    }

    public void setAllClusters(List<ClusterWithTemas> clusters) {
        allClusters.setValue(clusters);
    }

    public OposConfigEntity getCurrentConfig() {
        return config;
    }

    public void updateLiveData() {
        Timber.tag(TAG).i("Updating display data");
        //update clusters
        configRepository.findAllItemsByConfigId(config.getUid(), allClusters::postValue);
    }

    @Override
    protected void onCleared() {
        Timber.tag(TAG).i("Clearing Config VM");
        super.onCleared();
    }

}
