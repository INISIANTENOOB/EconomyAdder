package com.economyadder.api.conversor.impl.storm;

import com.google.common.collect.Lists;
import com.economyadder.model.account.historic.AccountBankHistoric;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.LinkedList;

/**
 * @author INISIANTENOOB
 */
@Getter
@AllArgsConstructor
public class StormEconomyUser {

    private final double coins;
    private final String jogador;
    private final LinkedList<AccountBankHistoric> transactions = Lists.newLinkedList();

}