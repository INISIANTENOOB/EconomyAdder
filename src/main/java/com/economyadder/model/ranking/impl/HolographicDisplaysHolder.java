package com.economyadder.model.ranking.impl;

import com.gmail.filoghost.holographicdisplays.api.Hologram;
import com.gmail.filoghost.holographicdisplays.api.HologramsAPI;
import com.economyadder.EconomyAdder;
import com.economyadder.model.ranking.IHologramHolder;
import org.bukkit.Location;

import java.util.List;

/**
 * @author INISIANTENOOB
 */
public class HolographicDisplaysHolder implements IHologramHolder {

    @Override
    public void destroyHolograms(List<String> holograms) {
        HologramsAPI.getHolograms(EconomyAdder.getInstance()).forEach(Hologram::delete);
    }

    @Override
    public String createHologram(Location location, List<String> lines) {
        Hologram hologram = HologramsAPI.createHologram(EconomyAdder.getInstance(), location);
        lines.forEach(hologram::appendTextLine);

        return "EconomyAdder";
    }

}
