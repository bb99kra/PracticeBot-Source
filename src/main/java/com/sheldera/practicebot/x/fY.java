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

public class fY
extends fX {
    private final Callable<Map<String, Map<String, Integer>>> aQc;
    private static final /* synthetic */ String aQd;

    public fY(String string, Callable<Map<String, Map<String, Integer>>> callable) {
        super(string);
        this.aQc = callable;
    }

    @Override
    public ga oU() {
        fZ fZ2 = new fZ();
        Map<String, Map<String, Integer>> map = this.aQc.call();
        if (map == null || map.isEmpty()) {
            return null;
        }
        boolean bl2 = true;
        for (Map.Entry<String, Map<String, Integer>> entry : map.entrySet()) {
            fZ fZ3 = new fZ();
            boolean bl3 = true;
            for (Map.Entry<String, Integer> entry2 : map.get(entry.getKey()).entrySet()) {
                fZ3.g(entry2.getKey(), entry2.getValue());
                bl3 = false;
            }
            if (bl3) continue;
            bl2 = false;
            fZ2.a(entry.getKey(), fZ3.oV());
        }
        if (bl2) {
            return null;
        }
        return new fZ().a(aQd, fZ2.oV()).oV();
    }

    static {
        aQd = nL.h("SqIHzF2t", 1708429481);
    }
}

