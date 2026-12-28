package com.german.openoposfsrs.repository;

import com.german.openoposfsrs.entity.*;

import java.util.List;
import java.util.function.Consumer;

public interface ConfigRepository {
    //Config Methods
    void loadInitial(Consumer<OposConfigEntity> callback);

    void findConfigById(Long id, Consumer<OposConfigEntity> callback);

    void findLastConfig(Consumer<OposConfigEntity> callback);

    void insert(OposConfigEntity tema);

    void delete(OposConfigEntity tema);

    void update(OposConfigEntity tema);

    //ClusterMethods
    void findClusterById(Long id, Consumer<ClusterEntity> callback);
    void findClusterLast(Consumer<ClusterEntity> callback);
    void findAllClusters(Consumer<List<ClusterEntity>> callback);
    void findAllClusterByConfigId(Long id, Consumer<List<ConfigWithCluster>> callback);
    void findAllItemsByConfigId(Long id, Consumer<List<ClusterWithTemas>> callback);
    void findClusterWithTemasByClusterId(Long id, Consumer<ClusterWithTemas> callback);
    void insert(ClusterEntity cluster);
    void update(ClusterEntity cluster);
    void delete(ClusterEntity cluster);
    void deleteClusterById(Long clusterId);
    void saveClusterWithTemas(ClusterWithTemas item, Runnable onDone);

    //Temas Methods
    void findTemaById(Long id, Consumer<TemaEntity> callback);
    void findTemaLast(Consumer<TemaEntity> callback);
    void findAllTemas(Consumer<List<TemaEntity>> callback);
    void insert(TemaEntity tema);
    void update(TemaEntity tema);
    void delete(TemaEntity tema);

}
