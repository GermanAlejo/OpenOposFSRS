package com.german.openoposfsrs.dao;

import androidx.room.Dao;
import androidx.room.Query;
import androidx.room.Insert;
import androidx.room.Update;
import androidx.room.Delete;

import com.german.openoposfsrs.entity.TemaEntity;

@Dao
public interface TemaDao {
    @Query("SELECT * FROM Temas t WHERE t.uid = :id")
    TemaEntity getById(Long id);

    @Insert
    long insert(TemaEntity tema);

    @Query("SELECT * FROM Temas t ORDER BY t.createdAt DESC LIMIT 1")
    TemaEntity findLast();

    @Update
    void update(TemaEntity tema);

    @Delete
    void delete(TemaEntity tema);
}
