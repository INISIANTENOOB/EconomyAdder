package com.economyadder.api.title;

import com.economyadder.util.ColorUtil;
import lombok.val;
import org.bukkit.entity.Player;

import java.util.List;

/**
 * @author INISIANTENOOB
 */
class BukkitTitleAPI implements InternalTitleAPI {

    static final String SEPARATOR = "<ea>";

    BukkitTitleAPI() {}

    @Override
    public void sendTitle(Player player, String message, int fadeIn, int stay, int fadeOut) {
        val split = ColorUtil.colored(message).split(SEPARATOR, 2);
        val title = split[0];
        val subtitle = split.length > 1 ? split[1] : "";

        player.sendTitle(title, subtitle, fadeIn, stay, fadeOut);
    }

    @Override
    public List<Object> buildPackets(String message, int fadeIn, int stay, int fadeOut) {
        return null;
    }

    @Override
    public void clearTitle(Player player) {
        player.resetTitle();
    }

}
