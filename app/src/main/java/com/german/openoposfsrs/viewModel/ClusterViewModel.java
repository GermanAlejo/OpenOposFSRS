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
import java.util.Objects;
import java.util.Optional;

import static com.german.openoposfsrs.utils.ActivityConstants.CLUSTER_ID_KEY;
import static com.german.openoposfsrs.utils.ActivityConstants.CONFIG_ID_KEY;

public class ClusterViewModel extends ViewModel {
    private static final String TAG = "ClusterViewModel";
    private final ConfigRepository configRepository;
    private OposConfigEntity config;
    private Long draftClusterId;
    private long nextTempid = -1;
    //Live data
    private final MutableLiveData<List<TemaEntity>> draftTemas = new MutableLiveData<>(new ArrayList<>());
    private final MutableLiveData<String> draftName = new MutableLiveData<>("");
    private final MutableLiveData<Boolean> isDone = new MutableLiveData<>(false);
    private final MutableLiveData<String> titleError = new MutableLiveData<>();

    public LiveData<String> getTitleError() {
        return titleError;
    }

    //helper methods
    public LiveData<List<TemaEntity>> getDraftTemas() {
        return draftTemas;
    }

    /**
     * Find the tema with the id in the current list of temas
     *
     * @param temaId id of the tema to edit
     * @return the Tema to edit
     */
    public TemaEntity findDraftTema(Long temaId) {
        List<TemaEntity> draftTemaList = draftTemas.getValue();
        Optional<TemaEntity> opt = draftTemaList.stream()
                .filter(temaEntity -> Objects.equals(temaEntity.getUid(), temaId))
                .findFirst();
        return opt.orElse(null);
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
        Optional<Long> clusterIdOpt = Optional.ofNullable(handle.get(CLUSTER_ID_KEY));

        //Set config
        configIdOpt.ifPresentOrElse(configId ->
                configRepository.findConfigById(configId, loaded -> {
                    Timber.tag(TAG).i("Loading config from repo");
                    config = loaded;
                }), () -> {
            Timber.tag(TAG).e("Config id not found");
            throw new RuntimeException("Error config id not received");
        });
        //Set cluster and temas
        clusterIdOpt.ifPresent(clusterId ->
                configRepository.findClusterWithTemasByClusterId(clusterId, loaded -> {
                    Timber.tag(TAG).i("Loading cluster with id: %s", clusterId);
                    ClusterEntity loadedCluster = loaded.getCluster();
                    List<TemaEntity> loadedTemas = loaded.getTemas();
                    draftName.postValue(loadedCluster.getTitle());
                    draftTemas.postValue(new ArrayList<>(loadedTemas));
                    draftClusterId = loadedCluster.getUid();
                })
        );
    }


    /**
     * Method to avoid mutability
     *
     * @return a new Cluster with temas object
     */
    private ClusterWithTemas createNewItem() {
        ClusterEntity cluster;
        //set id to original
        if(draftClusterId != null) {
            cluster = new ClusterEntity(draftClusterId, draftName.getValue(), config.getUid());
        } else {
            cluster = new ClusterEntity(draftName.getValue(), config.getUid());
        }
        return new ClusterWithTemas(cluster, draftTemas.getValue());
    }

    public void setName(String name) {
        draftName.setValue(name);
    }

    //Create new tema and save into DB
    public void addTema(String title) {
        //Set without cluster
        TemaEntity tema = new TemaEntity(title, nextTempid--);
        List<TemaEntity> listAux = new ArrayList<>(draftTemas.getValue());
        listAux.add(tema);
        draftTemas.setValue(listAux);
    }

    public void removeTema(TemaEntity tema) {
        List<TemaEntity> listAux = new ArrayList<>(draftTemas.getValue());
        listAux.removeIf(t -> Objects.equals(t.getUid(), tema.getUid()));
        draftTemas.setValue(listAux);
    }

    /**
     * Replace the Tema edited with the updated version
     *
     * @param updated New Updated tema
     */
    public void updateTema(TemaEntity updated) {
        List<TemaEntity> updatedList = new ArrayList<>(draftTemas.getValue());
        for (int i = 0; i < updatedList.size(); i++) {
            TemaEntity current = updatedList.get(i);
            if (Objects.equals(updatedList.get(i).getUid(), current.getUid())) {
                updatedList.set(i, updated);
                break;
            }
        }
        draftTemas.setValue(updatedList);
    }

    public void cancelEdit() {
        isDone.postValue(true);
        if(draftClusterId == null) {
            //We are in edit mode
            return;
        }
        //Delete the cluster
        configRepository.deleteClusterById(draftClusterId);
    }

    /**
     * Save the cluster being created/edited
     *
     */
    public void saveCluster() {
        //Show error here
        if (draftName.getValue().isEmpty()) {
            Timber.tag(TAG).e("Name is empty");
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
