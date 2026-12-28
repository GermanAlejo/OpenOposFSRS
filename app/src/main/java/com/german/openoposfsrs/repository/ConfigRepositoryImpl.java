package com.german.openoposfsrs.repository;

import com.german.openoposfsrs.dao.ClusterDao;
import com.german.openoposfsrs.dao.ConfigDao;
import com.german.openoposfsrs.dao.TemaDao;
import com.german.openoposfsrs.db.AppDatabase;
import com.german.openoposfsrs.entity.*;
import timber.log.Timber;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.function.Consumer;

public class ConfigRepositoryImpl implements ConfigRepository {
    private static final String TAG = "ConfigRepositoryImpl";
    private final AppDatabase db;
    private final ConfigDao configDao;
    private final ClusterDao clusterDao;
    private final TemaDao temaDao;
    private final ExecutorService executorService;

    public ConfigRepositoryImpl(AppDatabase db) {
        this.db = db;
        this.configDao = db.configDao();
        this.clusterDao = db.clusterDao();
        this.temaDao = db.temaDao();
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

    //config methods
    @Override
    public void findConfigById(Long id, Consumer<OposConfigEntity> callback) {
        executorService.execute(() -> callback.accept(configDao.getById(id)));
    }

    @Override
    public void findLastConfig(Consumer<OposConfigEntity> callback) {
        executorService.execute(() -> callback.accept(configDao.findLast()));
    }

    @Override
    public void insert(OposConfigEntity config) {
        executorService.execute(() -> configDao.insert(config));
    }

    @Override
    public void delete(OposConfigEntity config) {
        executorService.execute(() -> configDao.delete(config));
    }

    @Override
    public void update(OposConfigEntity config) {
        executorService.execute(() -> configDao.update(config));
    }

    //Cluster methods
    @Override
    public void findAllClusters(Consumer<List<ClusterEntity>> callback) {
        executorService.execute(() -> callback.accept(clusterDao.findAll()));
    }

    @Override
    public void findClusterById(Long id, Consumer<ClusterEntity> callback) {
        executorService.execute(() -> callback.accept(clusterDao.findById(id)));
    }

    @Override
    public void findAllClusterByConfigId(Long id, Consumer<List<ConfigWithCluster>> callback) {
        executorService.execute(() -> callback.accept(clusterDao.findAllClustersByConfigId(id)));
    }

    @Override
    public void findAllItemsByConfigId(Long id, Consumer<List<ClusterWithTemas>> callback) {
        executorService.execute(() -> callback.accept(clusterDao.findAllItemsByConfigId(id)));
    }

    @Override
    public void findClusterWithTemasByClusterId(Long id, Consumer<ClusterWithTemas> callback) {
        executorService.execute(() -> callback.accept(clusterDao.findClusterWithTemasByClusterId(id)));
    }

    @Override
    public void findClusterLast(Consumer<ClusterEntity> callback) {
        executorService.execute(() -> callback.accept(clusterDao.findLast()));
    }

    @Override
    public void insert(ClusterEntity cluster) {
        executorService.execute(() -> clusterDao.insert(cluster));
    }

    @Override
    public void update(ClusterEntity cluster) {
        executorService.execute(() -> clusterDao.update(cluster));
    }

    @Override
    public void delete(ClusterEntity cluster) {
        executorService.execute(() -> clusterDao.delete(cluster));
    }

    @Override
    public void deleteClusterById(Long clusterId) {
        executorService.execute(() -> clusterDao.deleteById(clusterId));
    }

    @Override
    public void saveClusterWithTemas(ClusterWithTemas item, Runnable onDone) {
        executorService.execute(() -> {
            db.runInTransaction(() -> {
                ClusterEntity cluster = item.getCluster();
                long clusterId;
                //check if the cluster is already created
                if (cluster.getUid() == null || cluster.getUid() == 0) {
                    clusterId = clusterDao.insert(cluster);
                } else {
                    clusterDao.update(cluster);
                    clusterId = cluster.getUid();
                }

                List<TemaEntity> temas = item.getTemas();
                List<Long> keep = new ArrayList<>();
                for (TemaEntity t : temas) {
                    Long uid = t.getUid();
                    if (uid != null && uid > 0) {
                        keep.add(t.getUid());
                    }
                }

                if (keep.isEmpty()) temaDao.deleteAllByCluster(clusterId);
                else temaDao.deleteByClusterNotIn(clusterId, keep);

                for (TemaEntity t : temas) {
                    Long uid = t.getUid();
                    if (uid == null || uid < 0) {
                        t.setUid(null);
                    }
                    t.setClusterId(clusterId);
                }
                temaDao.upsertAll(temas);
            });
            onDone.run();
        });
    }

    //Temas methods
    @Override
    public void findTemaById(Long id, Consumer<TemaEntity> callback) {
        executorService.execute(() -> callback.accept(temaDao.findById(id)));
    }

    @Override
    public void findTemaLast(Consumer<TemaEntity> callback) {
        executorService.execute(() -> callback.accept(temaDao.findLast()));
    }

    @Override
    public void findAllTemas(Consumer<List<TemaEntity>> callback) {
        executorService.execute(() -> callback.accept(temaDao.findAll()));
    }

    @Override
    public void insert(TemaEntity tema) {
        executorService.execute(() -> temaDao.insert(tema));
    }

    @Override
    public void update(TemaEntity tema) {
        executorService.execute(() -> temaDao.update(tema));
    }

    @Override
    public void delete(TemaEntity tema) {
        executorService.execute(() -> temaDao.delete(tema));
    }
}
