package com.economyadder.api.conversor.impl.soekd;

import com.economyadder.api.conversor.Conversor;
import com.economyadder.model.account.Account;

import java.util.Set;

/**
 * @author INISIANTENOOB
 */
public class SOEconomyConversor extends Conversor {

    @Override
    public Set<Account> lookupPlayers() {
        return getExecutor().resultManyQuery(
                "SELECT * FROM " + getTable(),
                statement -> {},
                SOEconomyAdapter.class
        );
    }
}
