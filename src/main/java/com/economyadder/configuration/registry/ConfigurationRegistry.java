package com.economyadder.configuration.registry;

import com.henryfabio.minecraft.configinjector.bukkit.injector.BukkitConfigurationInjector;
import com.economyadder.EconomyAdder;
import com.economyadder.configuration.*;
import lombok.Data;

/**
 * @author INISIANTENOOB
 */
@Data(staticConstructor = "of")
public final class ConfigurationRegistry {

    private final EconomyAdder plugin;

    public void register() {
        BukkitConfigurationInjector configurationInjector = new BukkitConfigurationInjector(plugin);

        configurationInjector.saveDefaultConfiguration(
            plugin,
            "messages.yml",
            "ranking.yml",
            "inventories.yml",
            "discord.yml"
        );

        configurationInjector.injectConfiguration(
            FeatureValue.instance(),
            DiscordValue.instance(),
            MessageValue.instance(),
            RankingValue.instance(),
            InventoryValue.instance(),
            PurseValue.instance()
        );

        getPlugin().getLogger().info("Configurações registradas e injetadas com sucesso.");
    }

}
