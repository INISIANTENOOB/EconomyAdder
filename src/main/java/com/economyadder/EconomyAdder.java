package com.economyadder;

import com.google.common.base.Stopwatch;
import com.henryfabio.minecraft.inventoryapi.manager.InventoryManager;
import com.henryfabio.sqlprovider.connector.SQLConnector;
import com.henryfabio.sqlprovider.executor.SQLExecutor;
import com.economyadder.api.PurseAPI;
import com.economyadder.api.backup.BackupManager;
import com.economyadder.api.conversor.ConversorManager;
import com.economyadder.api.conversor.ConversorRegistry;
import com.economyadder.api.group.GroupWrapperManager;
import com.economyadder.api.title.InternalAPIMapping;
import com.economyadder.api.title.InternalTitleAPI;
import com.economyadder.command.bukkit.registry.CommandRegistry;
import com.economyadder.command.discord.registry.DiscordCommandRegistry;
import com.economyadder.configuration.DiscordValue;
import com.economyadder.configuration.FeatureValue;
import com.economyadder.configuration.registry.ConfigurationRegistry;
import com.economyadder.dao.SQLProvider;
import com.economyadder.dao.repository.AccountRepository;
import com.economyadder.listener.ListenerRegistry;
import com.economyadder.model.account.storage.AccountStorage;
import com.economyadder.model.discord.manager.PayActionDiscordManager;
import com.economyadder.model.interactions.registry.InteractionRegistry;
import com.economyadder.placeholder.registry.PlaceholderRegistry;
import com.economyadder.ranking.CustomRankingRegistry;
import com.economyadder.ranking.manager.LocationManager;
import com.economyadder.ranking.storage.RankingStorage;
import com.economyadder.ranking.util.RankingChatBody;
import com.economyadder.vault.registry.VaultHookRegistry;
import com.economyadder.views.registry.InventoryRegistry;
import lombok.Getter;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Entity;
import org.bukkit.plugin.java.JavaPlugin;
import org.jetbrains.annotations.NotNull;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.attribute.BasicFileAttributes;
import java.nio.file.attribute.FileTime;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;

/**
 * Compilada para Java 8 (ver build.gradle): não use {@code val} nem APIs do Java 9+ aqui,
 * e não toque em outras classes do plugin antes da verificação de versão.
 *
 * @author INISIANTENOOB
 */
@Getter
public final class EconomyAdder extends JavaPlugin {

    private boolean supported;

    private InternalTitleAPI internalTitleAPI;

    private SQLConnector sqlConnector;
    private SQLExecutor sqlExecutor;

    private AccountRepository accountRepository;

    private AccountStorage accountStorage;
    private RankingStorage rankingStorage;

    private BackupManager backupManager;
    private LocationManager locationManager;
    private ConversorManager conversorManager;
    private GroupWrapperManager groupWrapperManager;
    private PayActionDiscordManager payActionDiscordManager;

    private InteractionRegistry interactionRegistry;
    private DiscordCommandRegistry discordCommandRegistry;

    private RankingChatBody rankingChatBody;

    private File npcFile;
    private File conversorsFile;
    private File configFile;

    private FileConfiguration npcConfig;
    private FileConfiguration conversorsConfig;
    private FileConfiguration config;

    @Override
    public void onLoad() {
        supported = ServerCompatibility.isSupported();
        if (!supported) return;

        npcFile = new File(getDataFolder(), "npcs.yml");
        if (!npcFile.exists()) saveResource("npcs.yml", false);

        npcConfig = YamlConfiguration.loadConfiguration(npcFile);

        configFile = new File(getDataFolder(), "configuration.yml");
        if (!configFile.exists()) saveResource("configuration.yml", false);

        config = YamlConfiguration.loadConfiguration(configFile);

        conversorsFile = new File(getDataFolder(), "conversors.yml");
        if (!conversorsFile.exists()) saveResource("conversors.yml", false);

        conversorsConfig = YamlConfiguration.loadConfiguration(conversorsFile);
    }

    @Override
    public void onEnable() {
        if (!supported) {
            getLogger().severe("Versão não suportada.");
            getLogger().severe("Servidor: " + ServerCompatibility.serverVersion()
                    + " (Java " + ServerCompatibility.javaVersion() + ")"
                    + " | Suportado: " + ServerCompatibility.SUPPORTED_RANGE);

            getServer().getPluginManager().disablePlugin(this);
            return;
        }

        getLogger().info("Iniciando carregamento do plugin.");

        Stopwatch loadTime = Stopwatch.createStarted();
        sqlConnector = SQLProvider.of(this).setup(null);
        sqlExecutor = new SQLExecutor(sqlConnector);

        accountRepository = new AccountRepository(sqlExecutor);
        accountStorage = new AccountStorage(accountRepository);

        conversorManager = new ConversorManager(accountRepository);
        rankingStorage = new RankingStorage();
        backupManager = new BackupManager();
        locationManager = new LocationManager();
        groupWrapperManager = new GroupWrapperManager();
        interactionRegistry = new InteractionRegistry();
        discordCommandRegistry = new DiscordCommandRegistry();
        rankingChatBody = new RankingChatBody();

        internalTitleAPI = InternalAPIMapping.create();

        String nickValue = getConfig().getString("plugin.configuration.save-method", "NICK");
        boolean nickMode = nickValue.equalsIgnoreCase("NICK");

        accountStorage.init(nickMode);
        interactionRegistry.init();

        InventoryManager.enable(this);

        ConfigurationRegistry.of(this).register();
        CommandRegistry.of(this).register();
        VaultHookRegistry.of(this).register();
        InventoryRegistry.of(this).register();
        ConversorRegistry.of(this).register();

        Bukkit.getScheduler().runTaskLater(this, () -> {
            PlaceholderRegistry.of(this).register();
            CustomRankingRegistry.of(this).register();
            ListenerRegistry.of(this).register();

            if (!PurseAPI.init()) getLogger().info("Sistema de bolsa de valores desativado.");
            else PurseAPI.getInstance(); // force purse update

            groupWrapperManager.init();

            // bump money top one time and add, if enabled, stands/npcs
            rankingStorage.updateRanking(true);

            registerPayDiscordManager();
            discordCommandRegistry.init();

            purgeBackups();
        }, 150L);

        loadTime.stop();
        getLogger().log(Level.INFO, "Plugin inicializado com sucesso. ({0})", loadTime);
    }

    @Override
    public void onDisable() {
        if (!supported || accountStorage == null) return;

        accountStorage.flushData();
        unloadRanking();

        if (FeatureValue.get(FeatureValue::autoBackup)) {
            CompletableFuture.completedFuture(
                    backupManager.createBackup(null, null, accountRepository, false, false)
            ).join(); // freeze thread
        }
    }

    private void unloadRanking() {
        CustomRankingRegistry customRanking = CustomRankingRegistry.getInstance();
        if (customRanking.isEnabled()) {
            if (customRanking.getHologramAPI().isShutdownCompatible()) {
                customRanking.getHologramAPI().getHolder().destroyHolograms(null);
            }

            Location location = locationManager.getLocation(1);
            if (location != null) {
                for (Entity entity : location.getWorld().getEntities()) {
                    if (entity.hasMetadata("economyadder")) {
                        entity.remove();
                    }
                }
            }

            getLogger().info("Sistema de ranking visual descarregado com sucesso");
        }
    }

    private void purgeBackups() {
        File path = new File("plugins/EconomyAdder/backups");
        if (!path.exists()) return;

        File[] list = path.listFiles();
        if (list == null) return;

        for (File file : list) {
            try {
                BasicFileAttributes basicFileAttributes = Files.readAttributes(file.toPath(), BasicFileAttributes.class);

                FileTime fileTime = basicFileAttributes.creationTime();
                if (fileTime.toMillis() > System.currentTimeMillis() - TimeUnit.DAYS.toMillis(7)) continue;

                if (file.delete()) {
                    getLogger().info("O backup " + file.getName() + " foi apagado por ser muito antigo.");
                } else {
                    getLogger().warning("Não foi possível apagar o backup " + file.getName() + ".");
                }
            } catch (Exception exception) {
                getLogger().warning("Ocorreu um erro ao tentar apagar o backup " + file.getName() + ".");
            }
        }
    }

    private void registerPayDiscordManager() {
        if (!DiscordValue.get(DiscordValue::enable) || !Bukkit.getPluginManager().isPluginEnabled("DiscordSRV")) return;
        payActionDiscordManager = new PayActionDiscordManager(accountStorage);
    }

    @Override
    public void saveConfig() {
        try {
            getConfig().save(configFile);
        } catch (IOException ex) {
            getLogger().log(Level.SEVERE, "Não foi possível salvar o arquivo " + configFile, ex);
        }
    }

    public @NotNull FileConfiguration getConfig() {
        return config != null ? config : super.getConfig();
    }

    public static EconomyAdder getInstance() {
        return getPlugin(EconomyAdder.class);
    }

}
