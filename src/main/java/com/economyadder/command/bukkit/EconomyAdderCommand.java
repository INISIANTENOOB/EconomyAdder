package com.economyadder.command.bukkit;

import com.gmail.filoghost.holographicdisplays.api.Hologram;
import com.gmail.filoghost.holographicdisplays.api.HologramsAPI;
import com.google.common.base.Stopwatch;
import com.henryfabio.sqlprovider.executor.SQLExecutor;
import com.economyadder.EconomyAdder;
import com.economyadder.api.backup.BackupManager;
import com.economyadder.api.backup.response.ResponseType;
import com.economyadder.api.conversor.ConversorManager;
import com.economyadder.configuration.MessageValue;
import com.economyadder.dao.SQLProvider;
import com.economyadder.dao.repository.AccountRepository;
import com.economyadder.model.account.storage.AccountStorage;
import com.economyadder.ranking.CustomRankingRegistry;
import com.economyadder.ranking.storage.RankingStorage;
import com.economyadder.ranking.types.NPCRunnable;
import com.economyadder.util.ColorUtil;
import lombok.RequiredArgsConstructor;
import lombok.val;
import me.saiintbrisson.minecraft.command.annotation.Command;
import me.saiintbrisson.minecraft.command.annotation.Optional;
import me.saiintbrisson.minecraft.command.command.Context;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;

import java.io.File;
import java.util.Arrays;

/**
 * @author INISIANTENOOB
 */
@RequiredArgsConstructor
public final class EconomyAdderCommand {

    private final BackupManager backupManager;
    private final RankingStorage rankingStorage;
    private final AccountStorage accountStorage;
    private final ConversorManager conversorManager;

    @Command(
            name = "economyadder",
            aliases = {"ea", "eadder", "economy"},
            permission = "economyadder.admin",
            async = true
    )
    public void onCommand(Context<CommandSender> context) {
        for (String s : ColorUtil.colored(MessageValue.get(MessageValue::adminCommand))) {
            context.sendMessage(s);
        }
    }

    @Command(
            name = "economyadder.backup",
            permission = "economyadder.admin",
            async = true
    )
    public void onBackupCommand(Context<CommandSender> context,
                                @Optional String name) {
        context.sendMessage(ColorUtil.colored("&aIniciando criação do backup."));

        val backup = backupManager.createBackup(
                context.getSender(),
                name,
                accountStorage.getAccountRepository(),
                false,
                true
        );

        if (backup.getResponseType() == ResponseType.NAME_IN_USE) {
            context.sendMessage(ColorUtil.colored(
                    "&cJá existe um backup com este nome",
                    "&a&LDICA: &fDeixe o nome vazio para gerar um backup com a data e hora atual."
            ));
            return;
        }

        if (backup.getResponseType() == ResponseType.BACKUP_IN_PROGRESS) {
            context.sendMessage(ColorUtil.colored("&cJá existe um backup em andamento."));
        }
    }

    @Command(
            name = "economyadder.forceupdate",
            permission = "economyadder.admin",
            async = true
    )
    public void onForceRankingUpdate(Context<CommandSender> context) {
        context.sendMessage(ColorUtil.colored("&aIniciando atualização do ranking"));

        if (!rankingStorage.updateRanking(true)) {
            context.sendMessage(ColorUtil.colored("&cNão foi possível atualizar o ranking"));
            return;
        }

        context.sendMessage(ColorUtil.colored("&aRanking atualizado com sucesso."));
    }

    @Command(
            name = "economyadder.rankingdebug",
            permission = "economyadder.admin",
            async = true
    )
    public void onRankingDebug(Context<CommandSender> context) {
        val pluginManager = Bukkit.getPluginManager();
        if (!pluginManager.isPluginEnabled("HolographicDisplays")) {
            context.sendMessage(ColorUtil.colored("&cO plugin HolographicDisplays precisa estar ativo para usar esta função."));
            return;
        }

        for (val world : Bukkit.getWorlds()) {
            for (val entity : world.getEntities()) {
                if (!entity.hasMetadata("economyadder")) continue;
                entity.remove();
            }
        }

        HologramsAPI.getHolograms(EconomyAdder.getInstance()).forEach(Hologram::delete);
        val runnable = CustomRankingRegistry.getInstance().getRunnable();
        if (runnable instanceof NPCRunnable) {
            val npcRunnable = (NPCRunnable) runnable;
            npcRunnable.clearPositions();
        }

        context.sendMessage(ColorUtil.colored("&aTodos os NPCs, ArmorStands e Hologramas foram limpos com sucesso."));
    }

    @Command(
            name = "economyadder.read",
            permission = "economyadder.admin",
            usage = "/economyadder read (nome) (backup ou restaurar)",
            async = true
    )
    public void onReadBackupCommand(Context<CommandSender> context,
                                    String name,
                                    String type) {

        if (!type.equalsIgnoreCase("backup") && !type.equalsIgnoreCase("restaurar")) {

            context.sendMessage(ColorUtil.colored("&cTipo inválido."));
            return;

        }

        var folderName = type.equalsIgnoreCase("restaurar") ? "restauration" : "backups";
        var typeFancy = type.equalsIgnoreCase("restaurar") ? "ponto de restauração" : "backup";

        var fileName = name.endsWith(".json") ? name : name + ".json";

        val file = new File(EconomyAdder.getInstance().getDataFolder(), folderName + "/" + fileName);
        if (!file.exists()) {

            val folder = new File(EconomyAdder.getInstance().getDataFolder(), folderName);
            val files = folder.list();
            if (files == null) {

                context.sendMessage(ColorUtil.colored(
                        "&cVocê não possui nenhum " + typeFancy + " criado."
                ));
                return;

            }

            context.sendMessage(ColorUtil.colored(
                    "&cO nome do " + typeFancy + " inserido é inválido, valores válidos:",
                    "&e" + Arrays.asList(files)
            ));
            return;

        }

        context.sendMessage(ColorUtil.colored(
                "&aIniciando leitura do " + typeFancy + " &2" + fileName + "&a."
        ));

        backupManager.loadBackup(context.getSender(), file, type.equalsIgnoreCase("restaurar"), true);

    }

    @Command(
            name = "economyadder.swipedata",
            permission = "economyadder.admin",
            usage = "/economyadder swipedata <tomysql, tosqlite>",
            async = true
    )
    public void onSwipeDataCommand(Context<CommandSender> context, String option) {

        if (!conversorManager.checkConversorAvailability(context.getSender())) return;

        if (!option.equalsIgnoreCase("tomysql") && !option.equalsIgnoreCase("tosqlite")) {

            context.sendMessage(ColorUtil.colored(
                    "&cConversores válidos: tomysql, tosqlite"
            ));
            return;

        }

        val stopwatch = Stopwatch.createStarted();
        conversorManager.setConverting(true);

        val jdbcUrl = EconomyAdder.getInstance()
                .getSqlConnector()
                .getDatabaseType()
                .getJdbcUrl();

        if (option.equalsIgnoreCase("tomysql") && !jdbcUrl.contains("mysql")) {

            context.sendMessage(ColorUtil.colored(
                    "&cVocê precisa habilitar o mysql na config e reiniciar o servidor antes."
            ));
            return;

        } else if (option.equalsIgnoreCase("tosqlite") && !jdbcUrl.contains("sqlite")) {

            context.sendMessage(ColorUtil.colored(
                    "&cVocê precisa desabilitar o mysql na config e reiniciar o servidor antes."
            ));
            return;

        }

        val type = option.equalsIgnoreCase("tomysql") ? "SQLite" : "MySQL";
        val sqlProvider = SQLProvider.of(EconomyAdder.getInstance());

        val sqlConnector = sqlProvider.setup(type);
        if (sqlConnector == null) {

            context.sendMessage(ColorUtil.colored(
                    "&cVocê não configurou a conexão do " + type + " corretamente."
            ));
            return;

        }

        val repository = new AccountRepository(new SQLExecutor(sqlConnector));
        accountStorage.flushData();

        val accounts = repository.selectAll("");
        if (accounts.isEmpty()) {

            context.sendMessage(ColorUtil.colored(
                    "&cOPS! Não tem nenhum dado para converter."
            ));
            return;

        }

        conversorManager.startConversion(
                context.getSender(),
                accounts,
                "Enviando para " + type,
                stopwatch
        );

    }

    @Command(
            name = "economyadder.converter",
            permission = "economyadder.admin",
            usage = "/economyadder converter <conversor>",
            async = true
    )
    public void onConverterCommand(Context<CommandSender> context,
                                   String option) {

        if (!conversorManager.checkConversorAvailability(context.getSender())) return;

        val conversor = conversorManager.getByName(option);
        if (conversor == null) {
            context.sendMessage(ColorUtil.colored(
                    "&cConversor inválido, conversores válidos: " + conversorManager.availableConversors())
            );
            return;
        }

        val stopwatch = Stopwatch.createStarted();
        conversorManager.setConverting(true);
        accountStorage.flushData();

        val accounts = conversor.lookupPlayers();
        if (accounts == null || accounts.isEmpty()) {
            context.sendMessage(ColorUtil.colored(
                    "&cOPS! Não tem nenhum dado para converter ou a conexão é inválida."
            ));
            conversorManager.setConverting(false);
            return;
        }

        conversorManager.startConversion(
                context.getSender(),
                accounts,
                conversor.getConversorName(),
                stopwatch
        );

    }

}
