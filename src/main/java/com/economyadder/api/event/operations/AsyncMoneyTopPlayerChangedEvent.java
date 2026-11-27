package com.economyadder.api.event.operations;

import com.economyadder.api.event.EconomyEvent;
import com.economyadder.model.account.SimpleAccount;
import lombok.Getter;
import lombok.Setter;
import org.bukkit.event.Cancellable;

import java.time.Instant;

/**
 * @author INISIANTENOOB
 */
@Getter
@Setter
public final class AsyncMoneyTopPlayerChangedEvent extends EconomyEvent implements Cancellable {

    private final SimpleAccount lastMoneyTop;
    private final SimpleAccount moneyTop;

    private final Instant updateInstant = Instant.now();
    private boolean cancelled;

    public AsyncMoneyTopPlayerChangedEvent(SimpleAccount lastMoneyTop, SimpleAccount moneyTop) {
        super(true);
        this.lastMoneyTop = lastMoneyTop;
        this.moneyTop = moneyTop;
    }
}
