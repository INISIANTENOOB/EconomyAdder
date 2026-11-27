package com.economyadder.listener.events.update;

import com.economyadder.EconomyAdder;
import com.economyadder.api.event.operations.AsyncMoneyTopPlayerChangedEvent;
import com.economyadder.configuration.MessageValue;
import com.economyadder.configuration.RankingValue;
import com.economyadder.util.TitleUtils;
import lombok.val;
import org.bukkit.Bukkit;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;

import java.util.ArrayList;

/**
 * @author INISIANTENOOB
 */
public class TopUpdateListener implements Listener {

    @EventHandler(priority = EventPriority.MONITOR)
    public void onTopUpdate(AsyncMoneyTopPlayerChangedEvent event) {
        if (event.isCancelled()) return;

        val username = event.getMoneyTop().getUsername();
        if (MessageValue.get(MessageValue::enableMoneyTopMessage)) {
            val rawTitle = MessageValue.get(MessageValue::moneyTopTitle);
            val title = rawTitle == null ? "" : rawTitle.replace("$player", username);

            val message = new ArrayList<String>();
            for (val line : MessageValue.get(MessageValue::moneyTopMessage)) {
                message.add(line.replace("$player", username).replace("$coins", event.getMoneyTop().getBalanceFormated()));
            }

            val sendTitle = !title.trim().isEmpty();

            // evento assíncrono
            Bukkit.getScheduler().runTask(EconomyAdder.getInstance(), () -> {
                for (val onlinePlayer : Bukkit.getOnlinePlayers()) {
                    if (sendTitle) TitleUtils.sendTitle(onlinePlayer, title, 20, 20, 20);

                    for (val s : message) {
                        onlinePlayer.sendMessage(s);
                    }
                }
            });
        }

        for (String s : RankingValue.get(RankingValue::tycoonCommands)) {
            Bukkit.getScheduler().runTask(EconomyAdder.getInstance(), () -> Bukkit.dispatchCommand(
                    Bukkit.getConsoleSender(),
                    s.replace("$currentTycoon", username).replace("$lastTycoon", event.getLastMoneyTop().getUsername())
            ));
        }
    }

}
