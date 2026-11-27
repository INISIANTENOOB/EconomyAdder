package com.economyadder.api.conversor.impl.atlas;

import com.henryfabio.sqlprovider.executor.adapter.SQLResultAdapter;
import com.henryfabio.sqlprovider.executor.result.SimpleResultSet;
import com.economyadder.model.account.Account;

/**
 * @author INISIANTENOOB
 */
public class AtlasEconomyAdapter implements SQLResultAdapter<Account> {

    @Override
    public Account adaptResult(SimpleResultSet resultSet) {
        return Account.generate()
                .username(resultSet.get("jogador"))
                .balance(resultSet.get("coins"))
                .result();
    }
}
