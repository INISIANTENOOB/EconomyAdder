package com.economyadder.placeholder.registry;

import com.economyadder.EconomyAdder;
import com.economyadder.placeholder.EconomyPlaceholderHook;
import lombok.Data;
import org.bukkit.Bukkit;

/**
 * @author INISIANTENOOB
 */
@Data(staticConstructor = "of")
public final class PlaceholderRegistry {

    private final EconomyAdder plugin;

    public void register() {
        if (!Bukkit.getPluginManager().isPluginEnabled("PlaceholderAPI")) {
            plugin.getLogger().warning(
                    "Dependência não encontrada (PlaceholderAPI). A placeholder não poderá ser usada."
            );
            return;
        }

        new EconomyPlaceholderHook(plugin).register();
        plugin.getLogger().info("Placeholder registrada com sucesso!");
    }

}
