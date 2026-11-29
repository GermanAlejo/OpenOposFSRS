package com.german.openoposfsrs.repository;

import com.german.openoposfsrs.dao.ConfigDao;
import com.german.openoposfsrs.dao.TemaDao;
import com.german.openoposfsrs.entity.OposConfigEntity;
import com.german.openoposfsrs.entity.TemaEntity;
import timber.log.Timber;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.function.Consumer;

public class ConfigRepositoryImpl implements ConfigRepository {
    private static final String TAG = "ConfigRepositoryImpl";
    private final ConfigDao configDao;
    private final TemaDao temaDao;
    private final ExecutorService executorService;

    public ConfigRepositoryImpl (ConfigDao configDao, TemaDao temaDao) {
        this.configDao = configDao;
        this.temaDao = temaDao;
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

    @Override
    public void findAllConfigTemas(Long configId, Consumer<List<TemaEntity>> callback) {
        executorService.execute(() -> {
            List<TemaEntity> allTemas = temaDao.findAllTemasByConfigId(configId);
            if(allTemas == null) {
                Timber.tag(TAG).w("Null values in returned from dao");
                throw new RuntimeException("Null values in dao for temas");
            }
            callback.accept(allTemas);
        });
    }

    @Override
    public void newTema(TemaEntity newTema) {
        executorService.execute(() -> temaDao.insert(newTema));
    }
}
