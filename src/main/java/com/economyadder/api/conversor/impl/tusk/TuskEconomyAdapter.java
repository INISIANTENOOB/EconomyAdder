package com.economyadder.api.conversor.impl.tusk;

import com.henryfabio.sqlprovider.executor.adapter.SQLResultAdapter;
import com.henryfabio.sqlprovider.executor.result.SimpleResultSet;
import com.economyadder.model.account.Account;
import com.economyadder.util.NumberUtils;

/**
 * @author INISIANTENOOB
 */
public class TuskEconomyAdapter implements SQLResultAdapter<Account> {

    @Override
    public Account adaptResult(SimpleResultSet resultSet) {
        return Account.generate()
                .username(resultSet.get("name"))
                .balance(NumberUtils.parse(resultSet.get("coins")))
                .result();
    }
}
