package com.economyadder.api.event.operations;

import com.economyadder.api.event.EconomyEvent;
import com.economyadder.model.account.Account;
import lombok.Getter;
import lombok.Setter;
import org.bukkit.entity.Player;

/**
 * @author INISIANTENOOB
 */
@Getter
@Setter
public final class MoneyChangeEvent extends EconomyEvent {

    private final Player player;
    private final Account account;

    private final double currentAmount;
    private final String amountFormated;

    public MoneyChangeEvent(Player player, Account account, double currentAmount, String amountFormated) {
        super(false);
        this.player = player;
        this.account = account;
        this.currentAmount = currentAmount;
        this.amountFormated = amountFormated;
    }
}
