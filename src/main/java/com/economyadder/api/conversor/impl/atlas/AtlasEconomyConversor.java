package com.economyadder.api.conversor.impl.atlas;

import com.economyadder.api.conversor.Conversor;
import com.economyadder.model.account.Account;

import java.util.Set;

/**
 * @author INISIANTENOOB
 */
public class AtlasEconomyConversor extends Conversor {

    @Override
    public Set<Account> lookupPlayers() {
        return getExecutor().resultManyQuery(
                "SELECT * FROM " + getTable(),
                statement -> {
                },
                AtlasEconomyAdapter.class
        );
    }
}
