package com.economyadder.model.ranking;

import com.economyadder.model.ranking.impl.CMIHolder;
import com.economyadder.model.ranking.impl.DecentHologramsHolder;
import com.economyadder.model.ranking.impl.HolographicDisplaysHolder;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @author INISIANTENOOB
 */
@Getter
@AllArgsConstructor
public enum HologramSupportType {

    HOLOGRAPHIC_DISPLAYS("HolographicDisplays", new HolographicDisplaysHolder(), true),
    DECENT_HOLOGRAMS("DecentHolograms", new DecentHologramsHolder(), false),
    CMI("CMI", new CMIHolder(), true),
    NONE("", null, false);

    private final String pluginName;
    private final IHologramHolder holder;
    private final boolean shutdownCompatible;

}
