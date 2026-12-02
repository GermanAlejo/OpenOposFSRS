package com.german.openoposfsrs.entity;

import androidx.room.Embedded;
import androidx.room.Relation;

import java.util.ArrayList;
import java.util.List;

public class ClusterWithTemas {
    @Embedded
    private ClusterEntity cluster;

    @Relation(parentColumn = "uid", entityColumn = "clusterId")
    private List<TemaEntity> temas;

    /**
     * Full constructor
     * @param cluster
     * @param temas
     */
    public ClusterWithTemas(ClusterEntity cluster, List<TemaEntity> temas) {
        this.cluster = cluster;
        this.temas = temas;
    }

    public ClusterEntity getCluster() {
        return cluster;
    }

    public void setCluster(ClusterEntity cluster) {
        this.cluster = cluster;
    }

    public List<TemaEntity> getTemas() {
        return temas;
    }

    public void setTemas(List<TemaEntity> temas) {
        this.temas = temas;
    }
}
