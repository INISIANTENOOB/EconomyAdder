package com.economyadder.command.discord.impl;

import com.economyadder.EconomyAdder;
import com.economyadder.command.discord.Command;
import com.economyadder.configuration.DiscordValue;
import com.economyadder.ranking.storage.RankingStorage;
import com.economyadder.util.ColorUtil;
import github.scarsz.discordsrv.dependencies.jda.api.EmbedBuilder;
import github.scarsz.discordsrv.dependencies.jda.api.entities.Message;
import lombok.val;

import java.time.Instant;

/**
 * @author INISIANTENOOB
 */
public class TopMoneyCommand implements Command {

    private final RankingStorage rankingStorage = EconomyAdder.getInstance().getRankingStorage();

    @Override
    public void execute(Message message, String[] args) {
        if (rankingStorage.updateRanking(false)) {
            message.reply(DiscordValue.get(DiscordValue::loadingEmoji) + " Atualizando o ranking, aguarde alguns segundos.").queue();
            return;
        }

        val embedBuilder = new EmbedBuilder()
                .setTitle(DiscordValue.get(DiscordValue::topTitle))
                .setFooter(
                        DiscordValue.get(DiscordValue::topFooter),
                        DiscordValue.get(DiscordValue::topFooterImage)
                )
                .setColor(ColorUtil.getColorByHex(DiscordValue.get(DiscordValue::topColor)));

        if (DiscordValue.get(DiscordValue::topDate)) {
            embedBuilder.setTimestamp(Instant.now());
        }

        val bodyLines = EconomyAdder.getInstance().getRankingChatBody().getDiscordBodyLines();
        embedBuilder.setDescription(DiscordValue.get(DiscordValue::topDescription) + "\n\n" + bodyLines);
        message.reply(embedBuilder.build()).queue();
    }

}
