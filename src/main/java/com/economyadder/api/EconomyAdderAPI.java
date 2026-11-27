package com.economyadder.api;

import com.google.common.collect.Sets;
import com.economyadder.EconomyAdder;
import com.economyadder.dao.repository.AccountRepository;
import com.economyadder.model.account.Account;
import com.economyadder.model.account.SimpleAccount;
import com.economyadder.model.account.storage.AccountStorage;
import com.economyadder.ranking.storage.RankingStorage;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Collection;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.function.Predicate;
import java.util.stream.Stream;

/**
 * @author INISIANTENOOB
 */
@Getter
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class EconomyAdderAPI {

    @Getter
    private static final EconomyAdderAPI instance = new EconomyAdderAPI();

    private final AccountRepository accountRepository = EconomyAdder.getInstance().getAccountRepository();
    private final RankingStorage rankingStorage = EconomyAdder.getInstance().getRankingStorage();
    private final AccountStorage accountStorage = EconomyAdder.getInstance().getAccountStorage();

    /**
     * Search player in cache and sql
     * Can be null if player not exists in database & is offline
     * If player is online, the return value can't be null
     *
     * @param player an offline player
     * @return {@link Account} the account found
     */
    public @Nullable Account findAccountByPlayer(@NotNull OfflinePlayer player) {
        return accountStorage.findAccount(player);
    }

    /**
     * Search player in cache and sql
     * If player not exists in database, will create new account
     *
     * @param player an online player
     * @return {@link Account} the account found
     */
    public @NotNull Account findAccountByPlayer(@NotNull Player player) {
        return accountStorage.findAccount(player);
    }

    /**
     * Search player in cache and sql
     * Can be null if player not present in cache
     *
     * @param name player name
     * @return {@link Account} the account found
     */
    public @Nullable Account findAccountByName(@NotNull String name) {
        return accountStorage.findAccountByName(name);
    }

    /**
     * Retrieve all accounts loaded in cache.
     *
     * @return {@link Collection} with {@link CompletableFuture} accounts
     */
    public @NotNull Collection<CompletableFuture<Account>> retrieveCachedAccountsAsync() {
        return accountStorage.getCache().asMap().values();
    }

    /**
     * Retrieve all accounts loaded in cache.
     *
     * @return {@link Collection} with accounts
     * @deprecated Use {@link EconomyAdderAPI#retrieveCachedAccountsAsync()}
     */
    public @Deprecated
    @NotNull Collection<Account> retrieveCachedAccountsSync() {
        return accountStorage.getCache().synchronous().asMap().values();
    }

    /**
     * Search all accounts in cache to look for one with the entered custom filter.
     *
     * @param filter custom filter to search
     * @return {@link Stream} aplicated with filter
     * @deprecated Since 2.0.0
     */
    public @Deprecated
    @NotNull Stream<Account> findAccountByFilter(@NotNull Predicate<Account> filter) {
        return retrieveCachedAccountsAsync().stream()
                .map(future -> {

                    try {
                        return future.get();
                    } catch (InterruptedException | ExecutionException exception) {
                        Thread.currentThread().interrupt();
                        return null;
                    }

                })
                .filter(filter);
    }

    /**
     * Retrieve all accounts loaded in cache.
     *
     * @return {@link Set} with accounts
     * @deprecated Since 2.0.0
     */
    public @Deprecated
    @NotNull Set<CompletableFuture<Account>> allAccounts() {
        return Sets.newHashSet(retrieveCachedAccountsAsync());
    }

    /**
     * Retrieve top player
     *
     * @param movimentationRanking if true, will get the player with the largest amount of money moved, instead of the richest
     * @return player's account
     */
    public @Nullable SimpleAccount getTopPlayer(boolean movimentationRanking) {
        return rankingStorage.getTopPlayer(movimentationRanking);
    }

}
