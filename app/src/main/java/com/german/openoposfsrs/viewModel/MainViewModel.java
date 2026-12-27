package com.german.openoposfsrs.viewModel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.german.openoposfsrs.entity.OposConfigEntity;
import com.german.openoposfsrs.repository.ConfigRepository;
import timber.log.Timber;

public class MainViewModel extends ViewModel {
    private static final String TAG = "MainViewModel";
    private final MutableLiveData<OposConfigEntity> config = new MutableLiveData<>();

    public MainViewModel(ConfigRepository repo) {
        Timber.tag(TAG).i("Loading config from repo");
        repo.loadInitial(config::postValue);
    }
    public LiveData<OposConfigEntity> getConfig() { return config; }
}
