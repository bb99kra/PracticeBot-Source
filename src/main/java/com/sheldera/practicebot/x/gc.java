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

public class gc
extends fX {
    private final Callable<Map<String, Integer>> aRj;
    private static final /* synthetic */ String aRk;

    public gc(String string, Callable<Map<String, Integer>> callable) {
        super(string);
        this.aRj = callable;
    }

    @Override
    protected ga oU() {
        fZ fZ2 = new fZ();
        Map<String, Integer> map = this.aRj.call();
        if (map == null || map.isEmpty()) {
            return null;
        }
        boolean bl2 = true;
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            if (entry.getValue() == 0) continue;
            bl2 = false;
            fZ2.g(entry.getKey(), entry.getValue());
        }
        if (bl2) {
            return null;
        }
        return new fZ().a(aRk, fZ2.oV()).oV();
    }

    static {
        aRk = nL.h("6l+g6amd", -252643917);
    }
}

