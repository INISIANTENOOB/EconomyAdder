package com.economyadder.api.event.transaction;

import com.economyadder.api.event.EconomyEvent;
import com.economyadder.model.account.Account;
import lombok.Getter;
import lombok.Setter;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;
import org.bukkit.event.Cancellable;

/**
 * @author INISIANTENOOB
 */
@Getter
@Setter
public final class TransactionRequestEvent extends EconomyEvent implements Cancellable {

    private final Player player;
    private final OfflinePlayer target;
    private final Account account;
    private final double amount;
    private boolean cancelled;

    public TransactionRequestEvent(Player player, OfflinePlayer target, Account account, double amount) {
        super(false);
        this.player = player;
        this.target = target;
        this.account = account;
        this.amount = amount;
    }
}
