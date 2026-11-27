package com.henryfabio.minecraft.inventoryapi.item.util;

import com.economyadder.util.TypeUtil;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

public final class MaterialUtil {

    public static ItemStack convertFromLegacy(String materialName, int damage) {
        final Material material = TypeUtil.matchMaterial(materialName);
        return new ItemStack(material == null ? Material.BARRIER : material);
    }

}
