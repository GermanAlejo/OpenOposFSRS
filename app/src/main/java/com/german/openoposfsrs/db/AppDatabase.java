package com.german.openoposfsrs.db;


import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.TypeConverters;
import com.german.openoposfsrs.converter.OposConverter;
import com.german.openoposfsrs.dao.ClusterDao;
import com.german.openoposfsrs.dao.ConfigDao;
import com.german.openoposfsrs.dao.TemaDao;
import com.german.openoposfsrs.entity.ClusterEntity;
import com.german.openoposfsrs.entity.OposConfigEntity;
import com.german.openoposfsrs.entity.TemaEntity;

@Database(entities = {OposConfigEntity.class,  ClusterEntity.class, TemaEntity.class}, version = 1)
@TypeConverters(OposConverter.class)
public abstract class AppDatabase extends RoomDatabase {
    private static final String DB_NAME = "Opos.db";
    private static AppDatabase INSTANCE;
    public abstract ConfigDao configDao();
    public abstract ClusterDao clusterDao();
    public abstract TemaDao temaDao();

    public static AppDatabase getInstance(Context context) {
        if (INSTANCE == null) {
            INSTANCE = Room.databaseBuilder(
                    context.getApplicationContext(),
                    AppDatabase.class,
                    "Opos.db"
            ).build();
        }
        return INSTANCE;
    }

    public String getDBName(){
        return DB_NAME;
    }
}
