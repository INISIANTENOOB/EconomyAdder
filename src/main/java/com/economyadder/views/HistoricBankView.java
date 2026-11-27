package com.economyadder.views;

import com.henryfabio.minecraft.inventoryapi.editor.InventoryEditor;
import com.henryfabio.minecraft.inventoryapi.inventory.impl.paged.PagedInventory;
import com.henryfabio.minecraft.inventoryapi.item.InventoryItem;
import com.henryfabio.minecraft.inventoryapi.item.enums.DefaultItem;
import com.henryfabio.minecraft.inventoryapi.item.supplier.InventoryItemSupplier;
import com.henryfabio.minecraft.inventoryapi.viewer.Viewer;
import com.henryfabio.minecraft.inventoryapi.viewer.configuration.border.Border;
import com.henryfabio.minecraft.inventoryapi.viewer.configuration.impl.ViewerConfigurationImpl;
import com.henryfabio.minecraft.inventoryapi.viewer.impl.paged.PagedViewer;
import com.economyadder.configuration.InventoryValue;
import com.economyadder.model.account.historic.AccountBankHistoric;
import com.economyadder.model.account.storage.AccountStorage;
import com.economyadder.model.account.transaction.TransactionType;
import com.economyadder.util.DateFormatUtil;
import com.economyadder.util.NumberUtils;
import com.economyadder.views.button.InventoryButton;
import lombok.val;
import org.bukkit.Material;

import java.util.LinkedList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @author INISIANTENOOB
 */
public final class HistoricBankView extends PagedInventory {

    private final AccountStorage accountStorage;

    public HistoricBankView(AccountStorage accountStorage) {
        super(
                "economyadder.bank.historic",
                InventoryValue.get(InventoryValue::historicInventoryName),
                54
        );

        this.accountStorage = accountStorage;
    }

    @Override
    protected void configureInventory(Viewer viewer, InventoryEditor editor) {
        ViewerConfigurationImpl.Paged configuration = viewer.getConfiguration();

        configuration.backInventory("economyadder.main");
        configuration.previousPageSlot(0);
        configuration.nextPageSlot(8);
        configuration.itemPageLimit(28);
        configuration.border(Border.of(1));

        editor.setItem(49, DefaultItem.BACK.toInventoryItem(viewer));
    }

    @Override
    protected List<InventoryItemSupplier> createPageItems(PagedViewer viewer) {
        val player = viewer.getPlayer();
        val account = accountStorage.findAccount(player);

        List<InventoryItemSupplier> items = new LinkedList<>();
        for (AccountBankHistoric transaction : account.getTransactions()) {
            items.add(() -> {
                val targetName = transaction.getTarget();

                val date = DateFormatUtil.of(transaction.getMilli());
                val transactionMessage = (transaction.getType() == TransactionType.WITHDRAW
                        ? InventoryValue.get(InventoryValue::withdrawMessage)
                        : InventoryValue.get(InventoryValue::depositMessage))
                        .replace("@target", targetName);

                val item = InventoryButton.builder()
                        .materialData(Material.AIR)
                        .displayName(InventoryValue.get(InventoryValue::historicDisplayName).replace("@message", transactionMessage))
                        .nickname(InventoryValue.get(InventoryValue::historicSkullName))
                        .lore(InventoryValue.get(InventoryValue::historicLore).stream()
                                .map(line -> line
                                        .replace("@target", targetName)
                                        .replace("@date", date)
                                        .replace("@action", transaction.getType().getMessage())
                                        .replace("@message", transactionMessage)
                                        .replace("@amount", NumberUtils.format(transaction.getAmount()))
                                )
                                .collect(Collectors.toList())
                        )
                        .build();

                String target = transaction.getTarget();
                if (target.equalsIgnoreCase("Banco")) target = "MrSnowDK";
                if (target.equalsIgnoreCase("Cheque")) target = "Tom25W";

                return InventoryItem.of(item.getItemStack(target));
            });

        }

        return items;
    }

}
