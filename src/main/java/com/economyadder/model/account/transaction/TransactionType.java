package com.economyadder.model.account.transaction;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @author INISIANTENOOB
 */
@AllArgsConstructor
public enum TransactionType {

    DEPOSIT("Recebeu"),
    WITHDRAW("Enviou");

    @Getter private final String message;

}
