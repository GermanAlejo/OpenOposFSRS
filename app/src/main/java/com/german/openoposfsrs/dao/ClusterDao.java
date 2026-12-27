package com.german.openoposfsrs.dao;

import androidx.room.*;
import com.german.openoposfsrs.entity.ClusterEntity;
import com.german.openoposfsrs.entity.ClusterWithTemas;
import com.german.openoposfsrs.entity.ConfigWithCluster;

import java.util.List;

@Dao
public interface ClusterDao {

    @Insert
    long insert(ClusterEntity cluster);

    @Query("SELECT * FROM Cluster c WHERE c.uid = :id")
    ClusterEntity findById(Long id);

    @Query("SELECT * FROM Cluster")
    List<ClusterEntity> findAll();

    @Query("SELECT * FROM Cluster c ORDER BY c.createdAt DESC LIMIT 1")
    ClusterEntity findLast();

    @Query("""
            SELECT * FROM Cluster c
            WHERE c.configId = :id
            ORDER BY c.createdAt
            """)
    List<ConfigWithCluster> findAllClustersByConfigId(Long id);

    @Update
    void update(ClusterEntity tema);

    @Delete
    void delete(ClusterEntity tema);

    @Transaction
    @Query("""
        SELECT * FROM CLUSTER c
        WHERE c.uid = :id
        """)
    ClusterWithTemas findClusterWithTemasByClusterId(Long id);

    @Transaction
    @Query("""
            SELECT * FROM Cluster c
            WHERE c.configId = :id
            ORDER BY createdAt
            """)
    List<ClusterWithTemas> findAllItemsByConfigId(Long id);

}
