package com.economyadder.views.registry;

import com.economyadder.EconomyAdder;
import com.economyadder.views.BankView;
import com.economyadder.views.HistoricBankView;
import com.economyadder.views.RankingView;
import lombok.Getter;
import lombok.Setter;

/**
 * @author INISIANTENOOB
 */
@Getter
public final class InventoryRegistry {

    @Getter private static final InventoryRegistry instance = new InventoryRegistry();

    private BankView bankView;
    private RankingView rankingView;
    private HistoricBankView historicBankView;
    @Setter private EconomyAdder plugin;

    public static InventoryRegistry of(EconomyAdder plugin) {
        instance.setPlugin(plugin);
        return instance;
    }

    public void register() {
        this.historicBankView = new HistoricBankView(plugin.getAccountStorage()).init();
        this.bankView = new BankView(plugin.getAccountStorage()).init();
        this.rankingView = new RankingView().init();

        getPlugin().getLogger().info("Inventários registrados com sucesso");
    }

}
