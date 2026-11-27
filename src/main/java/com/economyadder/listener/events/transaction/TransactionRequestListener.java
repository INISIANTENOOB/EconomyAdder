package com.economyadder.listener.events.transaction;

import com.economyadder.EconomyAdder;
import com.economyadder.api.event.transaction.TransactionRequestEvent;
import com.economyadder.configuration.FeatureValue;
import com.economyadder.configuration.MessageValue;
import com.economyadder.model.account.storage.AccountStorage;
import com.economyadder.model.account.transaction.Transaction;
import com.economyadder.model.account.transaction.TransactionType;
import com.economyadder.util.NumberUtils;
import lombok.val;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;

/**
 * @author INISIANTENOOB
 */
public final class TransactionRequestListener implements Listener {

    private final AccountStorage accountStorage = EconomyAdder.getInstance().getAccountStorage();

    @EventHandler(priority = EventPriority.LOWEST)
    public void onRequest(TransactionRequestEvent event) {
        if (event.isCancelled()) return;

        val player = event.getPlayer();
        val target = event.getTarget();
        val targetAccount = event.getAccount();
        val amount = event.getAmount();

        if (target.getUniqueId().compareTo(player.getUniqueId()) == 0) {
            player.sendMessage(MessageValue.get(MessageValue::isYourself));

            event.setCancelled(true);

            return;
        }

        val account = accountStorage.findAccount(player);
        if (NumberUtils.isInvalid(amount)) {
            player.sendMessage(MessageValue.get(MessageValue::invalidMoney));

            event.setCancelled(true);

            return;
        }

        val minValue = FeatureValue.get(FeatureValue::minTransactionValue);
        if (amount < minValue) {
            player.sendMessage(MessageValue.get(MessageValue::minValueNecessary)
                    .replace("$amount", NumberUtils.format(minValue))
            );

            event.setCancelled(true);

            return;
        }

        if (!account.hasAmount(amount)) {
            player.sendMessage(MessageValue.get(MessageValue::insufficientAmount));

            event.setCancelled(true);

            return;
        }

        targetAccount.createTransaction(
                Transaction.builder()
                        .player(target.isOnline() ? target.getPlayer() : null)
                        .owner(player.getName())
                        .amount(event.getAmount())
                        .transactionType(TransactionType.DEPOSIT)
                        .build()
        );

        account.createTransaction(
                Transaction.builder()
                        .player(player)
                        .owner(target.getName())
                        .amount(event.getAmount())
                        .transactionType(TransactionType.WITHDRAW)
                        .build()
        );

        player.sendMessage(
                MessageValue.get(MessageValue::paid).replace("$player", target.getName())
                        .replace("$amount", NumberUtils.format(amount))
        );

        if (target.isOnline()) {
            target.getPlayer().sendMessage(
                    MessageValue.get(MessageValue::received).replace("$player", player.getName())
                            .replace("$amount", NumberUtils.format(amount))
            );
        }
    }

}
