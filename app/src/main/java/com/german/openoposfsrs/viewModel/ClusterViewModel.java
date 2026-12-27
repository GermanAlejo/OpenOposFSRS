package com.german.openoposfsrs.viewModel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import com.german.openoposfsrs.entity.ClusterEntity;
import com.german.openoposfsrs.entity.ClusterWithTemas;
import com.german.openoposfsrs.entity.OposConfigEntity;
import com.german.openoposfsrs.entity.TemaEntity;
import com.german.openoposfsrs.repository.ConfigRepository;
import timber.log.Timber;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static com.german.openoposfsrs.utils.ActivityConstants.CONFIG_ID_KEY;

public class ClusterViewModel extends ViewModel {
    private static final String TAG = "ClusterViewModel";
    private final ConfigRepository configRepository;
    private OposConfigEntity config;
    //Live data
    private final MutableLiveData<List<TemaEntity>> draftTemas = new MutableLiveData<>(new ArrayList<>());
    private final MutableLiveData<String> draftName = new MutableLiveData<>("");
    private final MutableLiveData<Boolean> isDone = new MutableLiveData<>(false);

    //helper methods
    public LiveData<List<TemaEntity>> getDraftTemas() {
        return draftTemas;
    }

    public LiveData<String> getDraftName() {
        return draftName;
    }

    public LiveData<Boolean> isDone() {
        return isDone;
    }

    public ClusterViewModel(ConfigRepository configRepository, SavedStateHandle handle) {
        this.configRepository = configRepository;
        Optional<Long> configIdOpt = Optional.ofNullable(handle.get(CONFIG_ID_KEY));
        configIdOpt.ifPresentOrElse(configId ->
                configRepository.findConfigById(configId, loaded -> {
                    Timber.tag(TAG).i("Loading config from repo");
                    config = loaded;
                }), () -> {
            Timber.tag(TAG).e("Config id not found");
            throw new RuntimeException("Error config not found");
        });
    }


    //Create the cluster and save into DB
    private ClusterWithTemas createNewItem() {
        ClusterEntity cluster = new ClusterEntity(draftName.getValue(), config.getUid());
        return new ClusterWithTemas(cluster, draftTemas.getValue());
    }

    public void setName(String name) {
        draftName.setValue(name);
    }

    //Create new tema and save into DB
    public void addTema(String title) {
        //Set without cluster
        TemaEntity tema = new TemaEntity(title, -1L);
        List<TemaEntity> listAux = new ArrayList<>(draftTemas.getValue());
        listAux.add(tema);
        draftTemas.setValue(listAux);
    }

    public void removeTema(TemaEntity tema) {
        List<TemaEntity> listAux = new ArrayList<>(draftTemas.getValue());
        listAux.remove(tema);
        draftTemas.setValue(listAux);
    }

    public void cancelEdit() {
        isDone.postValue(true);
    }

    public void saveCluster() {
        //TODO Show error here
        if (draftName.getValue().isEmpty()) {
            return;
        }
        ClusterWithTemas item = createNewItem();
        configRepository.saveClusterWithTemas(item, () -> isDone.postValue(true));
    }

    @Override
    protected void onCleared() {
        Timber.tag(TAG).i("Clearing Cluster VM");
        super.onCleared();
    }
}
