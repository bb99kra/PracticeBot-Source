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

public class gd
extends fX {
    private final Callable<Map<String, Integer>> aRl;
    private static final /* synthetic */ String aRm;

    public gd(String string, Callable<Map<String, Integer>> callable) {
        super(string);
        this.aRl = callable;
    }

    @Override
    protected ga oU() {
        fZ fZ2 = new fZ();
        Map<String, Integer> map = this.aRl.call();
        if (map == null || map.isEmpty()) {
            return null;
        }
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            fZ2.a(entry.getKey(), new int[]{entry.getValue()});
        }
        return new fZ().a(aRm, fZ2.oV()).oV();
    }

    static {
        aRm = nL.h("LHOF2xdK", 978341913);
    }
}

