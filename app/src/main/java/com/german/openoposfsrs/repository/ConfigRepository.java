package com.german.openoposfsrs.repository;

import com.german.openoposfsrs.entity.OposConfigEntity;
import com.german.openoposfsrs.entity.TemaEntity;

import java.util.List;
import java.util.function.Consumer;

public interface ConfigRepository {
    void loadInitial(Consumer<OposConfigEntity> callback);

    void getConfigById(Long id, Consumer<OposConfigEntity> callback);

    void findLast(Consumer<OposConfigEntity> callback);

    void saveConfig(OposConfigEntity tema);

    void deleteConfig(OposConfigEntity tema);

    void updateConfig(OposConfigEntity tema);

    void findAllConfigTemas(Long configId, Consumer<List<TemaEntity>> callback);

    void newTema(TemaEntity tema);
}
