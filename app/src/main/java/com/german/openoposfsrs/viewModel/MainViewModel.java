package com.german.openoposfsrs.viewModel;

import androidx.lifecycle.ViewModel;
import com.german.openoposfsrs.entity.OposConfigEntity;
import com.german.openoposfsrs.repository.ConfigRepository;
import timber.log.Timber;

public class MainViewModel extends ViewModel {
    private static final String TAG = "MainViewModel";
    //private final ConfigRepository configRepository;
    //Unique config for user
    //private OposConfigEntity config;

    public MainViewModel() {
        //this.configRepository = configRepository;
        //configRepository.loadInitial(loaded -> {
        //    Timber.tag(TAG).i("Loading config from repo");
        //    config = loaded;
        //});
    }

    @Override
    protected void onCleared() {
        super.onCleared();

    }
}
