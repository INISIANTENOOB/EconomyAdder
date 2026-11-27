package com.economyadder.util;

import com.economyadder.EconomyAdder;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

/**
 * @author INISIANTENOOB
 */
public final class TypeUtil {

    public static Material swapLegacy(String material, String legacy) {
        try {
            return Material.valueOf(material);
        } catch (Exception exception) {
            return Material.valueOf(legacy);
        }
    }

    public static ItemStack convertFromLegacy(String materialName, int damage) {
        if (materialName == null || materialName.trim().isEmpty()) return null;

        final Material material = matchMaterial(materialName.trim());
        if (material == null || material.isAir() || !material.isItem()) {
            EconomyAdder.getInstance().getLogger().warning("Material " + materialName + " is invalid!");
            return null;
        }

        return new ItemStack(material);
    }

    public static Material matchMaterial(String materialName) {
        Material material = Material.matchMaterial(materialName);
        if (material != null) return material;

        // nomes antigos mais comuns que o fromLegacy do servidor não resolve bem
        switch (materialName.toUpperCase()) {
            case "SKULL_ITEM": return Material.PLAYER_HEAD;
            case "WATCH": return Material.CLOCK;
            case "SIGN": return Material.OAK_SIGN;
            case "WEB": return Material.COBWEB;
            case "BOOK_AND_QUILL": return Material.WRITABLE_BOOK;
            default: break;
        }

        try {
            return Material.matchMaterial(materialName, true);
        } catch (Throwable ignored) {
            return null;
        }
    }

}
