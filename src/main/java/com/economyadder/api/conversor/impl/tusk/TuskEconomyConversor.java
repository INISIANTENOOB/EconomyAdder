package com.economyadder.api.conversor.impl.tusk;

import com.economyadder.api.conversor.Conversor;
import com.economyadder.model.account.Account;

import java.util.Set;

/**
 * @author INISIANTENOOB
 */
public class TuskEconomyConversor extends Conversor {

    @Override
    public Set<Account> lookupPlayers() {
        return getExecutor().resultManyQuery(
                "SELECT * FROM " + getTable(),
                statement -> {},
                TuskEconomyAdapter.class
        );
    }

}
