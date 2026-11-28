package com.german.openoposfsrs.repository;

import com.german.openoposfsrs.dao.ConfigDao;
import com.german.openoposfsrs.entity.OposConfigEntity;
import timber.log.Timber;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.function.Consumer;

public class ConfigRepositoryImpl implements ConfigRepository {
    private static final String TAG = "ConfigRepositoryImpl";
    private final ConfigDao configDao;
    private final ExecutorService executorService;

    public ConfigRepositoryImpl (ConfigDao configDao) {
        this.configDao = configDao;
        executorService = Executors.newSingleThreadExecutor();
    }

    @Override
    public void loadInitial(Consumer<OposConfigEntity> callback) {
        executorService.execute(() -> {
            Timber.tag(TAG).i("Searching for OPOS Config");
            //Only have one for the moment
            OposConfigEntity config = configDao.findLast();
            if (config == null) {
                Timber.tag(TAG).i("Config not found - Creating new...");
                config = new OposConfigEntity("Configuracion Oposiciones");
                configDao.insert(config);
            }
            callback.accept(config);
        });
    }

    @Override
    public void getConfigById(Long id, Consumer<OposConfigEntity> callback) {
        executorService.execute(() -> callback.accept(configDao.getById(id)));
    }

    @Override
    public void findLast(Consumer<OposConfigEntity> callback) {
        executorService.execute(() -> callback.accept(configDao.findLast()));
    }

    @Override
    public void saveConfig(OposConfigEntity config) {
        executorService.execute(() -> configDao.insert(config));
    }

    @Override
    public void deleteConfig(OposConfigEntity config) {
        executorService.execute(() -> configDao.delete(config));
    }

    @Override
    public void updateConfig(OposConfigEntity config) {
        executorService.execute(() -> configDao.update(config));
    }
}
