package com.economyadder.api.title;

/**
 * @author INISIANTENOOB
 */
public enum InternalAPIMapping {

    BUKKIT;

    public static InternalTitleAPI create() {
        return new BukkitTitleAPI();
    }
}
