/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.EntityType
 */
package com.sheldera.nexusnpc.api;

import com.sheldera.practicebot.x.nL;
import java.util.Objects;
import java.util.UUID;
import org.bukkit.entity.EntityType;

public final class NexusNpcDescriptor {
    private final String aoC;
    private final String aoD;
    private final EntityType aoE;
    private final UUID aoF;
    private static final /* synthetic */ String aoG;
    private static final /* synthetic */ String aoH;
    private static final /* synthetic */ String aoI;
    private static final /* synthetic */ String aoJ;

    public NexusNpcDescriptor(UUID uUID, String string, String string2, EntityType entityType) {
        this.aoF = Objects.requireNonNull(uUID, aoG);
        this.aoD = Objects.requireNonNull(string, aoH);
        this.aoC = Objects.requireNonNull(string2, aoI);
        this.aoE = Objects.requireNonNull(entityType, aoJ);
    }

    public String iA() {
        return this.aoC;
    }

    public String iC() {
        return this.aoD;
    }

    public EntityType getType() {
        return this.aoE;
    }

    public UUID iE() {
        return this.aoF;
    }

    static {
        aoG = nL.h("3QMLFrgAztk=", 1801371757);
        aoH = nL.h("YuPhfVMqobg=", -343021911);
        aoI = nL.h("vcGDxzhSiwE4aQs=", 1199342674);
        aoJ = nL.h("OC5wxw==", -2142804497);
    }
}

