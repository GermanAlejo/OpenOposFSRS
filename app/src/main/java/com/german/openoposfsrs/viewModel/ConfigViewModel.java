package com.german.openoposfsrs.viewModel;

import androidx.lifecycle.ViewModel;
import com.german.openoposfsrs.entity.OposConfigEntity;
import com.german.openoposfsrs.repository.ConfigRepository;
import timber.log.Timber;

public class ConfigViewModel extends ViewModel {
    private static final String TAG = "ConfigViewModel";
    private final ConfigRepository configRepository;
    private OposConfigEntity config;

    public ConfigViewModel(ConfigRepository configRepository) {
        this.configRepository = configRepository;
        configRepository.loadInitial(loaded -> {
            Timber.tag(TAG).i("Loading config from repo");
            config = loaded;
        });
    }

    @Override
    protected void onCleared() {
        Timber.tag(TAG).i("Clearing timer");
        super.onCleared();
    }

}
