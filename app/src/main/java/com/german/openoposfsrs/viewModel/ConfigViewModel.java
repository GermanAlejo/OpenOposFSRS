package com.german.openoposfsrs.viewModel;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.german.openoposfsrs.BuildConfig;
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
    private final MutableLiveData<List<TemaEntity>> temasList = new MutableLiveData<>();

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
        configRepository.findAllConfigTemas(config.getUid(), temasResList -> {
            Timber.tag(TAG).i("Searching list of subjects");
            temasList.postValue(temasResList);
        });
    }

    public void createNewSubject(String title) {
        //TODO for testing
        title = temasList.getValue().size() + title;
        //Create empty subject
        TemaEntity newTema = new TemaEntity(title, config.getUid());
        configRepository.newTema(newTema);
        //Save into live data
        List<TemaEntity> temas = new ArrayList<>(temasList.getValue());
        temas.add(newTema);
        temasList.setValue(temas);
    }

    public MutableLiveData<List<TemaEntity>> getTemasList() {
        return temasList;
    }

    @Override
    protected void onCleared() {
        Timber.tag(TAG).i("Clearing timer");
        super.onCleared();
    }

}
