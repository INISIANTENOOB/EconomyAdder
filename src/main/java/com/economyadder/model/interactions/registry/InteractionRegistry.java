package com.economyadder.model.interactions.registry;

import com.economyadder.EconomyAdder;
import com.economyadder.model.interactions.manager.LookupInteractionManager;
import com.economyadder.model.interactions.manager.PayInteractionManager;
import lombok.Getter;

import java.util.ArrayList;
import java.util.List;

/**
 * @author INISIANTENOOB
 */
@Getter
public final class InteractionRegistry {

    // mega pog
    private final List<String> operation = new ArrayList<>();

    private PayInteractionManager payInteractionManager;
    private LookupInteractionManager lookupInteractionManager;

    public void init() {
        this.payInteractionManager = new PayInteractionManager().init();
        this.lookupInteractionManager = new LookupInteractionManager().init();

        EconomyAdder.getInstance().getLogger().info("Interações via chat registradas com sucesso.");
    }

}
