package com.german.openoposfsrs.db;


import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.TypeConverters;
import com.german.openoposfsrs.converter.OposConverter;
import com.german.openoposfsrs.dao.ConfigDao;
import com.german.openoposfsrs.entity.OposConfigEntity;

@Database(entities = {OposConfigEntity.class}, version = 1)
@TypeConverters(OposConverter.class)
public abstract class AppDatabase extends RoomDatabase {

    private static AppDatabase INSTANCE;
    public abstract ConfigDao configDao();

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
}
