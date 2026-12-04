/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.fZ;
import com.sheldera.practicebot.x.ga;
import com.sheldera.practicebot.x.nL;
import java.util.function.BiConsumer;

public abstract class fX {
    private final String aPX;
    private static final /* synthetic */ String aPY;
    private static final /* synthetic */ String aPZ;
    private static final /* synthetic */ String aQa;
    private static final /* synthetic */ String aQb;

    protected fX(String string) {
        if (string == null) {
            throw new IllegalArgumentException(aPY);
        }
        this.aPX = string;
    }

    protected abstract ga oU();

    public ga a(BiConsumer<String, Throwable> biConsumer, boolean bl2) {
        fZ fZ2 = new fZ();
        fZ2.s(aPZ, this.aPX);
        try {
            ga ga2 = this.oU();
            if (ga2 == null) {
                return null;
            }
            fZ2.a(aQa, ga2);
        }
        catch (Throwable throwable) {
            if (bl2) {
                biConsumer.accept(aQb + this.aPX, throwable);
            }
            return null;
        }
        return fZ2.oV();
    }

    static {
        aPY = nL.h("7AEnTVXEXG/EXjYZitOmb7CMRP8MH42Q", 360299929);
        aPZ = nL.h("G9BuS/PQZA==", -1710039674);
        aQa = nL.h("ghNkGg==", -913634061);
        aQb = nL.h("H2xbUbc3GkK261nMr8pVwnZyj3RdnjTwgzzEpCkxlD8roWweHgy5yD0Szeg=", 1892273389);
    }
}

