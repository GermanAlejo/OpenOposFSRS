package com.german.openoposfsrs.entity;

import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.PrimaryKey;
import androidx.room.TypeConverters;
import com.german.openoposfsrs.converter.OposConverter;
import com.german.openoposfsrs.utils.EntityEnums;

import java.time.Instant;
import java.util.Objects;


@Entity(tableName = "Tema",
        foreignKeys = @ForeignKey(
                entity = ClusterEntity.class,
                parentColumns = "uid",
                childColumns = "clusterId",
                onDelete = ForeignKey.CASCADE
        )
)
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
    //Relation to a cluster
    private Long clusterId;
    private Instant createdAt;

    public TemaEntity(String title, long clusterId) {
        this.title = title;
        this.difficulty = EntityEnums.Difficulty.EASY;
        this.state = EntityEnums.State.PENDING;
        this.weight = EntityEnums.Weight.LOW;
        this.clusterId = clusterId;
        this.createdAt = Instant.now();
    }

    /**
     * Deep copy method
     */
    public TemaEntity(TemaEntity otherToCopy) {
        this.uid = 0L;
        this.title = otherToCopy.getTitle();
        this.clusterId = otherToCopy.getClusterId();
        this.createdAt = Instant.now();
        this.difficulty = EntityEnums.Difficulty.EASY;
        this.state = EntityEnums.State.PENDING;
        this.weight = EntityEnums.Weight.LOW;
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

    public EntityEnums.Weight getWeight() {
        return weight;
    }

    public void setWeight(EntityEnums.Weight weight) {
        this.weight = weight;
    }

    public Long getClusterId() {
        return clusterId;
    }

    public void setClusterId(Long clusterId) {
        this.clusterId = clusterId;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        TemaEntity that = (TemaEntity) o;
        return Objects.equals(uid, that.uid) &&
                Objects.equals(title, that.title) &&
                difficulty == that.difficulty &&
                state == that.state &&
                weight == that.weight &&
                Objects.equals(clusterId, that.clusterId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(uid, title, difficulty, state, weight, clusterId);
    }
}
