package com.economyadder.model.interactions.manager;

import com.google.common.collect.Lists;
import com.economyadder.EconomyAdder;
import com.economyadder.configuration.MessageValue;
import com.economyadder.util.EventAwaiter;
import lombok.Getter;
import lombok.val;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.player.AsyncPlayerChatEvent;

import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;

/**
 * @author INISIANTENOOB
 */
public class LookupInteractionManager {

    @Getter private final List<String> usersInOperation = Lists.newArrayList();
    private Consumer<AsyncPlayerChatEvent> consumer;

    public void sendRequisition(Player player) {
        val interactionRegistry = EconomyAdder.getInstance().getInteractionRegistry();
        if (!interactionRegistry.getOperation().contains(player.getName()))
            interactionRegistry.getOperation().add(player.getName());

        EventAwaiter.newAwaiter(AsyncPlayerChatEvent.class, EconomyAdder.getInstance())
                .expiringAfter(1, TimeUnit.MINUTES)
                .withTimeOutAction(() -> {

                    player.sendMessage(MessageValue.get(MessageValue::noTime));
                    usersInOperation.remove(player.getName());

                })
                .filter(event -> event.getPlayer().getName().equals(player.getName()))
                .thenAccept(consumer)
                .await(true);
    }

    public LookupInteractionManager init() {
        consumer = event -> {
            event.setCancelled(true);

            val player = event.getPlayer();
            usersInOperation.remove(player.getName());

            String message = event.getMessage();
            if (message.equalsIgnoreCase("cancelar")) {
                player.sendMessage(MessageValue.get(MessageValue::interactionCancelled));
                return;
            }

            Bukkit.getScheduler().runTask(
                    EconomyAdder.getInstance(),
                    () -> player.performCommand("money ver " + message)
            );
        };

        return this;
    }

}
