/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.EntityType
 */
package com.sheldera.practicebot.x;

import java.util.UUID;
import org.bukkit.entity.EntityType;

final class fK {
    private final String anE;
    private final String anF;
    private final EntityType anG;
    private final UUID anH;

    fK(UUID uUID, String string, String string2, EntityType entityType) {
        this.anH = uUID;
        this.anF = string;
        this.anE = string2;
        this.anG = entityType;
    }

    String displayName() {
        return this.anE;
    }

    String hO() {
        return this.anF;
    }

    EntityType hP() {
        return this.anG;
    }

    UUID hQ() {
        return this.anH;
    }
}

