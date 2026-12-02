package com.german.openoposfsrs.dao;

import androidx.room.Dao;
import androidx.room.Query;
import androidx.room.Insert;
import androidx.room.Update;
import androidx.room.Delete;
import com.german.openoposfsrs.entity.ConfigWithCluster;
import com.german.openoposfsrs.entity.OposConfigEntity;

import java.util.List;

@Dao
public interface ConfigDao {

    @Query("SELECT * FROM Opos_config oc WHERE oc.uid = :id")
    OposConfigEntity getById(Long id);

    @Insert
    void insert(OposConfigEntity tema);

    @Query("SELECT * FROM Opos_config oc ORDER BY oc.createdAt DESC LIMIT 1")
    OposConfigEntity findLast();

    @Update
    void update(OposConfigEntity tema);

    @Delete
    void delete(OposConfigEntity tema);

    @Query("""
            SELECT * FROM Opos_config oc
            JOIN Cluster c ON c.configId = oc.uid
            WHERE oc.uid = :id
            """)
    ConfigWithCluster findClusterById(Long id);

    @Query("""
    SELECT * FROM Opos_config oc
    JOIN Cluster c ON c.configId = oc.uid
    ORDER BY c.createdAt
    """)
    List<ConfigWithCluster> findAllClusters();
}
