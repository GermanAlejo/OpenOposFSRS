package com.german.openoposfsrs.dao;

import androidx.room.Dao;
import androidx.room.Query;
import androidx.room.Insert;
import androidx.room.Update;
import androidx.room.Delete;

import com.german.openoposfsrs.entity.TemaEntity;

import java.util.List;

@Dao
public interface TemaDao {
    @Query("SELECT * FROM Tema t WHERE t.uid = :id")
    TemaEntity getById(Long id);

    @Insert
    long insert(TemaEntity tema);

    @Query("SELECT * FROM Tema t ORDER BY t.createdAt DESC LIMIT 1")
    TemaEntity findLast();

    @Query("SELECT * FROM Tema t WHERE t.configId = :configId")
    List<TemaEntity> findAllTemasByConfigId(Long configId);

    @Update
    void update(TemaEntity tema);

    @Delete
    void delete(TemaEntity tema);
}
