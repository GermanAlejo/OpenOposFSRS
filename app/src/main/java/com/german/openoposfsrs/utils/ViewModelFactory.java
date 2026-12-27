package com.german.openoposfsrs.utils;

import androidx.annotation.NonNull;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.SavedStateHandleSupport;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.german.openoposfsrs.OposApp;
import com.german.openoposfsrs.repository.ConfigRepository;
import com.german.openoposfsrs.viewModel.ClusterViewModel;
import com.german.openoposfsrs.viewModel.ConfigViewModel;
import com.german.openoposfsrs.viewModel.MainViewModel;
import timber.log.Timber;


public class ViewModelFactory implements ViewModelProvider.Factory {
    private static final String TAG = "ViewModelFactory";
    private static volatile ViewModelFactory INSTANCE = new ViewModelFactory();

    private ViewModelFactory() {
    }

    /**
     * The combination of volatile and synchronized ensures that we have thread safety
     * and return always the same object
     *
     * @return the instance of the factory
     */
    public static ViewModelFactory getViewModelFactoryInstance() {
        if (INSTANCE == null) {
            synchronized (ViewModelFactory.class) {
                if (INSTANCE == null) {
                    INSTANCE = new ViewModelFactory();
                }
            }
        }
        return INSTANCE;
    }

    @NonNull
    @Override
    @SuppressWarnings("unchecked")
    public <T extends ViewModel> T create(@NonNull Class<T> modelClass,
                                          @NonNull CreationExtras extras) {
        Timber.tag(TAG).i("Creating ViewModel in factory");
        OposApp app = (OposApp) extras.get(ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY);
        if(app == null) {
            Timber.tag(TAG).e("Error obtaining app instance cannot produce ViewModel");
            throw new RuntimeException("Cannot create view model");
        }

        SavedStateHandle handle = SavedStateHandleSupport.createSavedStateHandle(extras);
        ConfigRepository repo = app.getRepository();

        if(modelClass.isAssignableFrom(MainViewModel.class)) {
            return (T) new MainViewModel(repo);
        }
        if(modelClass.isAssignableFrom(ConfigViewModel.class)) {
            return (T) new ConfigViewModel(repo);
        }
        if(modelClass.isAssignableFrom(ClusterViewModel.class)) {
            return (T) new ClusterViewModel(repo, handle);
        }
        Timber.tag(TAG).e("Error in ViewModel factory");
        throw new IllegalArgumentException("Unknown ViewModel: " + modelClass);
    }
}