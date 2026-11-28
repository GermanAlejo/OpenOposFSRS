package com.german.openoposfsrs.entity;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.room.TypeConverters;
import com.german.openoposfsrs.converter.OposConverter;
import com.german.openoposfsrs.utils.EntityEnums;

import java.time.Instant;

//TODO: Add relation to bloques
@Entity(tableName = "Opos_config")
public class OposConfigEntity {
    @PrimaryKey(autoGenerate = true)
    private Long uid;

    private String title;

    @TypeConverters(OposConverter.class)
    private EntityEnums.Difficulty difficulty;

    @TypeConverters(OposConverter.class)
    private EntityEnums.State state;

    @TypeConverters(OposConverter.class)
    private Instant createdAt;

    public OposConfigEntity(String title) {
        this.title = title;
        this.difficulty = EntityEnums.Difficulty.EASY;
        this.state = EntityEnums.State.PENDING;
        this.createdAt = Instant.now();
    }

    public Long getUid() {
        return uid;
    }

    public void setUid(Long uid) {
        this.uid = uid;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public EntityEnums.Difficulty getDifficulty() {
        return difficulty;
    }

    public void setDifficulty(EntityEnums.Difficulty difficulty) {
        this.difficulty = difficulty;
    }

    public EntityEnums.State getState() {
        return state;
    }

    public void setState(EntityEnums.State state) {
        this.state = state;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }
}
