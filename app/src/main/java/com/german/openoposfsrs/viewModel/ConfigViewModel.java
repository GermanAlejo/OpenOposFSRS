package com.german.openoposfsrs.viewModel;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.german.openoposfsrs.entity.ClusterEntity;
import com.german.openoposfsrs.entity.ClusterWithTemas;
import com.german.openoposfsrs.entity.OposConfigEntity;
import com.german.openoposfsrs.entity.TemaEntity;
import com.german.openoposfsrs.repository.ConfigRepository;
import timber.log.Timber;

import java.util.ArrayList;
import java.util.List;

public class ConfigViewModel extends ViewModel {
    private static final String TAG = "ConfigViewModel";
    private final ConfigRepository configRepository;
    private OposConfigEntity config;
    //Live data
    private final MutableLiveData<List<ClusterEntity>> clusterList = new MutableLiveData<>();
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
        configRepository.findAllItemsByConfigId(config.getUid(), result -> {
            Timber.tag(TAG).i("Searching list of subjects");
            //List<ClusterEntity> clusterEntityList = result.stream()
            //        .filter(Objects::isNull)
            //        .flatMap(configWithCluster -> configWithCluster
            //                .getClusterList()
            //                .stream()
            //                .filter(Objects::nonNull)
            //        ).collect(Collectors.toList());
            //clusterList.postValue(clusterEntityList);
            allClusters.postValue(result);
        });
    }

    public void createNewCluster(String title) {
        ClusterEntity newCluster = new ClusterEntity(title, config.getUid());
        configRepository.insert(newCluster);
        //Save into live data
        List<ClusterWithTemas> items = new ArrayList<>(allClusters.getValue());
        ClusterWithTemas newTema = new ClusterWithTemas(newCluster, new ArrayList<>());
        items.add(newTema);
        allClusters.setValue(items);
    }

    public void createNewSubject(Long clusterId, String title) {
        //TODO for testing
        title = clusterList.getValue().size() + title;
        //Create empty subject
        TemaEntity newTema = new TemaEntity(title, config.getUid());
        newTema.setClusterId(clusterId);
        configRepository.insert(newTema);
    }

    public MutableLiveData<List<ClusterEntity>> getClusterList() {
        return clusterList;
    }

    public MutableLiveData<List<ClusterWithTemas>> getAllClusters() {
        return allClusters;
    }

    @Override
    protected void onCleared() {
        Timber.tag(TAG).i("Clearing timer");
        super.onCleared();
    }

}
