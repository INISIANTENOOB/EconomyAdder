package com.economyadder.api.conversor.impl.jheyson;

import com.henryfabio.sqlprovider.executor.adapter.SQLResultAdapter;
import com.henryfabio.sqlprovider.executor.result.SimpleResultSet;
import com.economyadder.model.account.Account;
import com.economyadder.util.NumberUtils;

/**
 * @author INISIANTENOOB
 */
public class JHEconomyAdapter implements SQLResultAdapter<Account> {

    @Override
    public Account adaptResult(SimpleResultSet resultSet) {
        return Account.generate()
                .username(resultSet.get("RealNick"))
                .balance(NumberUtils.parse(resultSet.get("Money")))
                .result();
    }
}
