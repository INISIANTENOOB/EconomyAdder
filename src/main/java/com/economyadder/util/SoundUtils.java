package com.economyadder.util;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import lombok.val;
import org.bukkit.NamespacedKey;
import org.bukkit.Registry;
import org.bukkit.Sound;
import org.bukkit.entity.Player;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.Locale;

/**
 * @author INISIANTENOOB
 */
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class SoundUtils {

    /**
     * Aceita BLOCK_NOTE_BLOCK_PLING ou block.note_block.pling.
     * Sound não é mais enum desde a 1.21.3, então não dá para usar Sound.valueOf.
     */
    public static Sound find(String name, Sound fallback) {
        if (name == null || name.trim().isEmpty()) return fallback;

        val normalized = name.trim();

        try {
            Field field = Sound.class.getField(normalized.toUpperCase(Locale.ROOT));
            if (Modifier.isStatic(field.getModifiers()) && Sound.class.isAssignableFrom(field.getType())) {
                return (Sound) field.get(null);
            }
        } catch (ReflectiveOperationException ignored) {
        }

        val key = NamespacedKey.fromString(normalized.toLowerCase(Locale.ROOT));
        if (key != null) {
            val sound = Registry.SOUNDS.get(key);
            if (sound != null) return sound;
        }

        return fallback;
    }

    public static void sendSound(Player player, Sound sound) {
        sendSound(player, sound, 0.5f, 1f);
    }

    public static void sendSound(Player player, Sound sound, float volume, float pitch) {
        player.playSound(player.getLocation(), sound, volume, pitch);
    }

}
