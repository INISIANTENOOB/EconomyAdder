package com.economyadder.listener.events.update;

import com.economyadder.api.PurseAPI;
import com.economyadder.api.event.operations.AsyncPurseUpdateEvent;
import com.economyadder.configuration.MessageValue;
import com.economyadder.util.ColorUtil;
import com.economyadder.util.SoundUtils;
import lombok.val;
import org.bukkit.Bukkit;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;

import java.util.stream.Collectors;

/**
 * @author INISIANTENOOB
 */
public class PurseListener implements Listener {

    @EventHandler(priority = EventPriority.MONITOR)
    public void onPurseUpdate(AsyncPurseUpdateEvent event) {
        if (event.isCancelled()) return;

        val purseAPI = PurseAPI.getInstance();
        purseAPI.setPurse(event.getNewValue());

        boolean equals = event.getNewValue() == event.getLastValue();
        boolean difference = event.getNewValue() > event.getLastValue();

        String operationIcon = MessageValue.get(MessageValue::equalsIcon);
        String operationMessage = MessageValue.get(MessageValue::equalsMessage);

        if (!equals) {

            operationIcon = difference
                    ? MessageValue.get(MessageValue::valuedIcon)
                    : MessageValue.get(MessageValue::devaluedIcon);

            operationMessage = difference
                    ? MessageValue.get(MessageValue::valuedMessage)
                    : MessageValue.get(MessageValue::devaluedMessage);

        }

        String finalOperationIcon = operationIcon;
        String finalOperationMessage = operationMessage;

        val message = MessageValue.get(MessageValue::purseUpdatedMessage).stream()
                .map(line -> line.replace("$lastvalue", event.getLastValue() + "%")
                        .replace("$operationIcon", finalOperationIcon)
                        .replace("$newvalue", event.getNewValue() + "%")
                        .replace("$operationMessage", finalOperationMessage))
                .map(ColorUtil::colored)
                .collect(Collectors.toList());

        val sound = SoundUtils.find(
                MessageValue.get(MessageValue::purseUpdatedSound),
                Sound.BLOCK_NOTE_BLOCK_PLING
        );

        for (Player onlinePlayer : Bukkit.getOnlinePlayers()) {
            SoundUtils.sendSound(onlinePlayer, sound);
            for (String line : message) onlinePlayer.sendMessage(line);
        }
    }

}
