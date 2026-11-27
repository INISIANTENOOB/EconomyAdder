package com.economyadder.util;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import lombok.val;
import net.md_5.bungee.api.ChatMessageType;
import net.md_5.bungee.api.chat.TextComponent;
import org.bukkit.entity.Player;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import java.util.Objects;

/**
 * Não usa o Adventure do Paper: o net.kyori é relocado no jar (packetevents), então os tipos não batem.
 *
 * @author INISIANTENOOB
 */
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class ActionBarUtils {

    public static void sendActionBar(@Nonnull Player player, @Nullable String message) {
        Objects.requireNonNull(player, "Cannot send action bar to null player");
        Objects.requireNonNull(message, "Cannot send a null actionbar message");

        val colored = ColorUtil.colored(message);
        try {
            player.spigot().sendMessage(ChatMessageType.ACTION_BAR, TextComponent.fromLegacyText(colored));
        } catch (Throwable throwable) {
            player.sendMessage(colored);
        }
    }

}
