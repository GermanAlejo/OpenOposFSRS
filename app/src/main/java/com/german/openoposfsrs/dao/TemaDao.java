package com.german.openoposfsrs.dao;

import androidx.room.Dao;
import androidx.room.Query;
import androidx.room.Insert;
import androidx.room.Update;
import androidx.room.Delete;
import androidx.room.Upsert;

import com.german.openoposfsrs.entity.TemaEntity;

import java.util.List;

@Dao
public interface TemaDao {
    @Query("SELECT * FROM Tema t WHERE t.uid = :id")
    TemaEntity findById(Long id);

    @Insert
    long insert(TemaEntity tema);

    @Query("SELECT * FROM Tema t ORDER BY t.createdAt DESC LIMIT 1")
    TemaEntity findLast();

    @Query("SELECT * FROM Tema")
    List<TemaEntity> findAll();

    @Update
    void update(TemaEntity tema);

    @Delete
    void delete(TemaEntity tema);

    @Upsert
    void upsertAll(List<TemaEntity> temas);

    @Query("DELETE FROM Tema WHERE clusterId = :clusterId")
    void deleteAllByCluster(long clusterId);

    @Query("DELETE FROM Tema WHERE clusterId = :clusterId AND uid NOT IN (:keepIds)")
    void deleteByClusterNotIn(long clusterId, List<Long> keepIds);
}
