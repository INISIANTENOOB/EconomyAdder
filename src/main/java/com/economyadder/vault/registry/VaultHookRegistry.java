package com.economyadder.vault.registry;

import com.economyadder.EconomyAdder;
import com.economyadder.vault.VaultEconomyHook;
import lombok.Data;
import net.milkbowl.vault.economy.Economy;
import org.bukkit.Bukkit;
import org.bukkit.plugin.ServicePriority;

/**
 * @author INISIANTENOOB
 */
@Data(staticConstructor = "of")
public final class VaultHookRegistry {

    private final EconomyAdder plugin;

    public VaultHookRegistry register() {
        Bukkit.getServer().getServicesManager()
                .register(
                        Economy.class,
                        new VaultEconomyHook(),
                        plugin,
                        ServicePriority.Highest
                );

        getPlugin().getLogger().info("Associação com o 'Vault' realizada com sucesso.");
        return this;
    }

}
