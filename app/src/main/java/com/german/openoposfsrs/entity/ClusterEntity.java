package com.german.openoposfsrs.entity;

import androidx.room.*;
import com.german.openoposfsrs.converter.OposConverter;
import com.german.openoposfsrs.utils.EntityEnums;

import java.time.Instant;

@Entity(tableName = "Cluster",
        foreignKeys = @ForeignKey(
                entity = OposConfigEntity.class,
                parentColumns = "uid",
                childColumns = "configId",
                onDelete = ForeignKey.CASCADE
        )
)
public class ClusterEntity {
    @PrimaryKey(autoGenerate = true)
    private Long uid;
    //Relation to config
    private Long configId;
    private String title;
    @TypeConverters(OposConverter.class)
    private EntityEnums.Difficulty difficulty;
    @TypeConverters(OposConverter.class)
    private EntityEnums.State state;
    @TypeConverters(OposConverter.class)
    private EntityEnums.Weight weight;
    private Instant createdAt;

    public ClusterEntity(String title, long configId) {
        this.title = title;
        this.difficulty = EntityEnums.Difficulty.EASY;
        this.state = EntityEnums.State.PENDING;
        this.weight = EntityEnums.Weight.LOW;
        this.configId = configId;
        this.createdAt = Instant.now();
    }

    /**
     * Constructor to copy Cluster in edit mode
     *
     */
    @Ignore
    public ClusterEntity(long uid, String title, long configId) {
        this.uid = uid;
        this.title = title;
        this.difficulty = EntityEnums.Difficulty.EASY;
        this.state = EntityEnums.State.PENDING;
        this.weight = EntityEnums.Weight.LOW;
        this.configId = configId;
        this.createdAt = Instant.now();
    }

    public Long getUid() {
        return uid;
    }

    public void setUid(Long uid) {
        this.uid = uid;
    }

    public Long getConfigId() {
        return configId;
    }

    public void setConfigId(Long configId) {
        this.configId = configId;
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

    public EntityEnums.Weight getWeight() {
        return weight;
    }

    public void setWeight(EntityEnums.Weight weight) {
        this.weight = weight;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }
}
