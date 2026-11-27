package com.economyadder.util;

import com.economyadder.EconomyAdder;
import lombok.val;
import org.bukkit.entity.Player;

/**
 * @author INISIANTENOOB
 */
public class TitleUtils {

    public static void sendTitle(Player player, String message, int fadeIn, int stay, int fadeOut) {
        val internalApi = EconomyAdder.getInstance().getInternalTitleAPI();
        if (internalApi == null) return;

        internalApi.sendTitle(player, message, fadeIn, stay, fadeOut);
    }

}
