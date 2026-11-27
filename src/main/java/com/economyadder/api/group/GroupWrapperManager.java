package com.economyadder.api.group;

import com.economyadder.EconomyAdder;
import com.economyadder.api.group.impl.VaultGroupWrapper;
import lombok.val;

/**
 * @author INISIANTENOOB
 */
public final class GroupWrapperManager {

    private GroupWrapper wrapper;

    public void init() {
        wrapper = new VaultGroupWrapper();

        wrapper.setup();

        EconomyAdder.getInstance().getLogger().info("[Grupos] Integrado com sucesso com o plugin '" + wrapper.getClass().getSimpleName() + "'");
    }

    public Group getGroup(String playerName) {
        return wrapper.getGroup(playerName);
    }

}
