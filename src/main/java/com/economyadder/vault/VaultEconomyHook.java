package com.economyadder.vault;

import com.economyadder.api.EconomyAdderAPI;
import com.economyadder.configuration.MessageValue;
import com.economyadder.model.account.Account;
import com.economyadder.model.account.storage.AccountStorage;
import com.economyadder.model.account.transaction.Transaction;
import com.economyadder.model.account.transaction.TransactionType;
import com.economyadder.util.NumberUtils;
import lombok.val;
import net.milkbowl.vault.economy.EconomyResponse;
import org.bukkit.OfflinePlayer;

/**
 * @author INISIANTENOOB
 */
public class VaultEconomyHook extends EconomyWrapper {

    private static final AccountStorage ACCOUNT_STORAGE = EconomyAdderAPI.getInstance().getAccountStorage();

    @Override
    public boolean isEnabled() {
        return true;
    }

    @Override
    public String getName() {
        return "EconomyAdder";
    }

    @Override
    public int fractionalDigits() {
        return 0;
    }

    @Override
    public String format(double amount) {
        return NumberUtils.format(amount);
    }

    @Override
    public String currencyNamePlural() {
        return MessageValue.get(MessageValue::coinsCurrency);
    }

    @Override
    public String currencyNameSingular() {
        return MessageValue.get(MessageValue::coinCurrency);
    }

    @Override
    public boolean hasAccount(OfflinePlayer player) {
        return ACCOUNT_STORAGE.findAccount(player) != null;
    }

    @Override
    public double getBalance(OfflinePlayer player) {
        val account = ACCOUNT_STORAGE.findAccount(player);
        return account == null ? 0 : account.getBalance();
    }

    @Override
    public boolean has(OfflinePlayer player, double amount) {
        if (NumberUtils.isInvalid(amount)) return false;

        val account = ACCOUNT_STORAGE.findAccount(player);
        if (account == null) return false;

        return account.hasAmount(amount);
    }

    @Override
    public EconomyResponse withdrawPlayer(OfflinePlayer player, double initialAmount) {
        if (initialAmount == 0 || NumberUtils.isInvalid(initialAmount)) {
            return new EconomyResponse(initialAmount, 0, EconomyResponse.ResponseType.FAILURE, "Valor inválido");
        }

        val account = ACCOUNT_STORAGE.findAccount(player);
        if (account != null) {
            return account.createTransaction(
                    Transaction.builder()
                            .player(player.isOnline() ? player.getPlayer() : null)
                            .amount(initialAmount)
                            .transactionType(TransactionType.WITHDRAW)
                            .build()
            );
        }

        return new EconomyResponse(
                initialAmount,
                0,
                EconomyResponse.ResponseType.FAILURE,
                "Conta inválida."
        );
    }

    @Override
    public EconomyResponse depositPlayer(OfflinePlayer player, double initialAmount) {
        if (initialAmount == 0 || NumberUtils.isInvalid(initialAmount)) {
            return new EconomyResponse(initialAmount, 0, EconomyResponse.ResponseType.FAILURE, "Valor inválido");
        }

        val account = ACCOUNT_STORAGE.findAccount(player);
        if (account != null) {
            return account.createTransaction(
                    Transaction.builder()
                            .player(player.isOnline() ? player.getPlayer() : null)
                            .amount(initialAmount)
                            .transactionType(TransactionType.DEPOSIT)
                            .build()
            );
        }

        return new EconomyResponse(
                initialAmount,
                0,
                EconomyResponse.ResponseType.FAILURE,
                "Conta inválida"
        );
    }

    @Override
    public boolean createPlayerAccount(OfflinePlayer player) {
        var account = ACCOUNT_STORAGE.findAccount(player);
        if (account != null) return false;

        account = Account.createDefault(player);
        ACCOUNT_STORAGE.put(account);
        ACCOUNT_STORAGE.saveOne(account);

        return true;
    }

}
