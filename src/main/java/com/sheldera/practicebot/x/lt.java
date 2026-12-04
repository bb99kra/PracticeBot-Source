/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.practicebot.x.nL;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public final class lt {
    private static final Set<UUID> bNY;
    private static volatile boolean enabled;
    private static final /* synthetic */ String bNZ;

    private lt() {
    }

    public static boolean e1(NPC nPC) {
        if (!enabled || nPC == null) {
            return false;
        }
        UUID uUID = nPC.iE();
        if (bNY.contains(uUID)) {
            return true;
        }
        try {
            if (nPC.mU().has(bNZ)) {
                bNY.add(uUID);
                return true;
            }
            for (Trait trait : nPC.nd()) {
                if (trait == null || !bNZ.equalsIgnoreCase(trait.getName())) continue;
                bNY.add(uUID);
                return true;
            }
        }
        catch (RuntimeException runtimeException) {
            // empty catch block
        }
        return false;
    }

    public static void setEnabled(boolean bl2) {
        enabled = bl2;
        if (!bl2) {
            bNY.clear();
        }
    }

    static {
        bNZ = nL.h("Ej5ittBPQOEd5yI=", 1565010205);
        bNY = ConcurrentHashMap.newKeySet();
    }
}

