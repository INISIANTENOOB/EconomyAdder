package com.economyadder.views.button.parser;

import com.economyadder.util.ColorUtil;
import com.economyadder.util.TypeUtil;
import com.economyadder.views.button.InventoryButton;
import com.economyadder.views.button.model.ButtonType;
import lombok.val;
import org.bukkit.Material;
import org.bukkit.configuration.ConfigurationSection;

import java.util.stream.Collectors;

/**
 * @author INISIANTENOOB
 */
public final class InventoryButtonParser {

    public InventoryButton parse(ConfigurationSection section) {
        val itemStack = TypeUtil.convertFromLegacy(
                section.getString("material", ""),
                (byte) section.getInt("data", 0));

        return InventoryButton.builder()
                .displayName(ColorUtil.colored(section.getString("displayName")))
                .lore(section.getStringList("lore").stream()
                        .map(ColorUtil::colored)
                        .collect(Collectors.toList()))
                .materialData(itemStack == null ? Material.AIR : itemStack.getType())
                .nickname(section.getString("skullName"))
                .inventorySlot(section.getInt("inventorySlot"))
                .buttonType(ButtonType.valueOf(section.getString("identifier")))
                .build();
    }

}
