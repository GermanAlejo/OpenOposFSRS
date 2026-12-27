package com.german.openoposfsrs.utils;

import com.german.openoposfsrs.entity.ClusterEntity;

public final class Listeners {
    public interface ClusterListener {
        void onClusterClicked(ClusterEntity cluster);
    }
}
