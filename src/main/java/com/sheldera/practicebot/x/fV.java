/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.fX;
import com.sheldera.practicebot.x.fZ;
import com.sheldera.practicebot.x.ga;
import com.sheldera.practicebot.x.nL;
import java.util.Map;
import java.util.concurrent.Callable;

public class fV
extends fX {
    private final Callable<Map<String, int[]>> aPT;
    private static final /* synthetic */ String aPU;

    public fV(String string, Callable<Map<String, int[]>> callable) {
        super(string);
        this.aPT = callable;
    }

    @Override
    protected ga oU() {
        fZ fZ2 = new fZ();
        Map<String, int[]> map = this.aPT.call();
        if (map == null || map.isEmpty()) {
            return null;
        }
        boolean bl2 = true;
        for (Map.Entry<String, int[]> entry : map.entrySet()) {
            if (entry.getValue().length == 0) continue;
            bl2 = false;
            fZ2.a(entry.getKey(), entry.getValue());
        }
        if (bl2) {
            return null;
        }
        return new fZ().a(aPU, fZ2.oV()).oV();
    }

    static {
        aPU = nL.h("JouEqLIS", 913840928);
    }
}

