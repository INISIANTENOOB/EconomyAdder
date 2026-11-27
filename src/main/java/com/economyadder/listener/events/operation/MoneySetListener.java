package com.economyadder.listener.events.operation;

import com.economyadder.EconomyAdder;
import com.economyadder.api.event.operations.MoneyChangeEvent;
import com.economyadder.api.event.operations.MoneySetEvent;
import com.economyadder.configuration.MessageValue;
import com.economyadder.model.account.storage.AccountStorage;
import com.economyadder.util.NumberUtils;
import lombok.val;
import org.bukkit.Bukkit;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;

/**
 * @author INISIANTENOOB
 */
public final class MoneySetListener implements Listener {

    private final AccountStorage accountStorage = EconomyAdder.getInstance().getAccountStorage();

    @EventHandler(priority = EventPriority.MONITOR)
    public void onSet(MoneySetEvent event) {
        if (event.isCancelled()) return;

        val sender = event.getSender();
        val target = event.getTarget();
        val amount = event.getAmount();

        val targetAccount = accountStorage.findAccount(target);
        if (targetAccount == null) {
            sender.sendMessage(MessageValue.get(MessageValue::invalidTarget));
            return;
        }

        if (Double.isNaN(amount) || amount < 1) {
            sender.sendMessage(MessageValue.get(MessageValue::invalidMoney));
            return;
        }

        targetAccount.setBalance(amount);

        sender.sendMessage(MessageValue.get(MessageValue::setAmount)
                .replace("$player", target.getName())
                .replace("$amount", NumberUtils.format(amount))
        );

        if (!target.isOnline()) return;

        val player = target.getPlayer();
        val moneyChangeEvent = new MoneyChangeEvent(
                player,
                targetAccount,
                targetAccount.getBalance(),
                targetAccount.getBalanceFormated()
        );

        Bukkit.getPluginManager().callEvent(moneyChangeEvent);

    }

}
