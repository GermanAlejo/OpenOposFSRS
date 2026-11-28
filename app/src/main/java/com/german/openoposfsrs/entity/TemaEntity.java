package com.german.openoposfsrs.entity;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.room.TypeConverters;
import com.german.openoposfsrs.converter.OposConverter;
import com.german.openoposfsrs.utils.EntityEnums;

import java.time.Instant;


@Entity(tableName = "Temas")
public class TemaEntity {
    @PrimaryKey(autoGenerate = true)
    private Long uid;
    private String title;
    @TypeConverters(OposConverter.class)
    private EntityEnums.Difficulty difficulty;
    @TypeConverters(OposConverter.class)
    private EntityEnums.State state;
    @TypeConverters(OposConverter.class)
    private EntityEnums.Weight weight;
    private Instant createdAt;

    public TemaEntity(String title) {
        this.title = title;
        this.difficulty = EntityEnums.Difficulty.EASY;
        this.state = EntityEnums.State.PENDING;
        this.weight = EntityEnums.Weight.LOW;
        this.createdAt = Instant.now();
    }

    public TemaEntity(String title, EntityEnums.Difficulty difficulty, EntityEnums.State state,
                      EntityEnums.Weight weight) {
        this.title = title;
        this.difficulty = difficulty;
        this.state = state;
        this.weight = weight;
        this.createdAt = Instant.now();
    }
}
