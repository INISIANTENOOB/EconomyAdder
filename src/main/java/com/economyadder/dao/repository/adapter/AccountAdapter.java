package com.economyadder.dao.repository.adapter;

import com.henryfabio.sqlprovider.executor.adapter.SQLResultAdapter;
import com.henryfabio.sqlprovider.executor.result.SimpleResultSet;
import com.economyadder.model.account.Account;
import com.economyadder.util.BankHistoricParserUtil;
import lombok.val;

/**
 * @author INISIANTENOOB
 */
public final class AccountAdapter implements SQLResultAdapter<Account> {

    @Override
    public Account adaptResult(SimpleResultSet resultSet) {
        String accountOwner = resultSet.get("owner");
        String transactions = resultSet.get("transactions");

        double accountBalance = resultSet.get("balance");
        double movimentedBalance = resultSet.get("movimentedBalance");

        int transactionsQuantity = resultSet.get("transactionsQuantity");
        int receiveCoins = resultSet.get("receiveCoins");

        val accountBankHistorics = BankHistoricParserUtil.unparse(transactions);
        return Account.generate()
                .username(accountOwner)
                .balance(accountBalance)
                .receiveCoins(receiveCoins != 0)
                .movimentedBalance(movimentedBalance)
                .transactionsQuantity(transactionsQuantity)
                .transactions(accountBankHistorics)
                .result();
    }

}
