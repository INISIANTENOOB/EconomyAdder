package com.economyadder.dao.repository.adapter;

import com.henryfabio.sqlprovider.executor.adapter.SQLResultAdapter;
import com.henryfabio.sqlprovider.executor.result.SimpleResultSet;
import com.economyadder.model.account.SimpleAccount;
import com.economyadder.util.NumberUtils;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import java.util.UUID;

/**
 * @author INISIANTENOOB
 */
public final class SimpleAccountAdapter implements SQLResultAdapter<SimpleAccount> {

    @Override
    public SimpleAccount adaptResult(SimpleResultSet resultSet) {
        String accountOwner = resultSet.get("owner");

        if (accountOwner.length() > 16) {
            final Player player = Bukkit.getPlayer(UUID.fromString(accountOwner));

            if (player != null) {
                accountOwner = player.getName();
            }
        }

        double accountBalance = resultSet.get("balance");
        double movimentedBalance = resultSet.get("movimentedBalance");

        int transactionsQuantity = resultSet.get("transactionsQuantity");

        return SimpleAccount.generate()
            .username(accountOwner)
            .balanceFormated(NumberUtils.format(accountBalance))
            .movimentedBalanceFormated(NumberUtils.format(movimentedBalance))
            .transactionsQuantity(transactionsQuantity)
            .result();
    }

}
