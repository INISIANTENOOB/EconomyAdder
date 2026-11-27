package com.economyadder.model.account;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

/**
 * @author INISIANTENOOB
 */
@Data
@Builder(builderMethodName = "generate", buildMethodName = "result")
@AllArgsConstructor(access = AccessLevel.PROTECTED)
public class SimpleAccount {

    private final String username;
    private final String balanceFormated;
    private final String movimentedBalanceFormated;
    private final String tycoonTag;

    private final int transactionsQuantity;

}
