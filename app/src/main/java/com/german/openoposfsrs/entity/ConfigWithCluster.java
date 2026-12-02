package com.german.openoposfsrs.entity;

import androidx.room.Embedded;
import androidx.room.Relation;

import java.util.List;

public class ConfigWithCluster {
    @Embedded
    private OposConfigEntity oposConfig;

    @Relation(parentColumn = "uid", entityColumn = "configId")
    private List<ClusterEntity> clusterList;

    public ConfigWithCluster(OposConfigEntity oposConfig, List<ClusterEntity> clusterList) {
        this.oposConfig = oposConfig;
        this.clusterList = clusterList;
    }

    public OposConfigEntity getOposConfig() {
        return oposConfig;
    }

    public void setOposConfig(OposConfigEntity oposConfig) {
        this.oposConfig = oposConfig;
    }

    public List<ClusterEntity> getClusterList() {
        return clusterList;
    }

    public void setClusterList(List<ClusterEntity> clusterList) {
        this.clusterList = clusterList;
    }
}
