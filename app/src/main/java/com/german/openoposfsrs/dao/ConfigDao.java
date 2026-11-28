package com.german.openoposfsrs.dao;

import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.german.openoposfsrs.entity.OposConfigEntity;

public interface ConfigDao {

    @Query("SELECT * FROM Opos_config oc WHERE oc.uid = :id")
    OposConfigEntity getById(Long id);

    @Insert
    long insert(OposConfigEntity tema);

    @Query("SELECT * FROM Opos_config oc ORDER BY oc.createdAt DESC LIMIT 1")
    OposConfigEntity findLast();

    @Update
    void update(OposConfigEntity tema);

    @Delete
    void delete(OposConfigEntity tema);
}
