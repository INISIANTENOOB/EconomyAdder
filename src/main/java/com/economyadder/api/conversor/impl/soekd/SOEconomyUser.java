package com.economyadder.api.conversor.impl.soekd;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @author INISIANTENOOB
 */
@Getter
@AllArgsConstructor
public class SOEconomyUser {

    private final String playerName;
    private final double money;
    private final boolean togglePayment;

}
