/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.fX;
import com.sheldera.practicebot.x.fZ;
import com.sheldera.practicebot.x.ga;
import com.sheldera.practicebot.x.nL;
import java.util.concurrent.Callable;

public class gf
extends fX {
    private final Callable<Integer> aRp;
    private static final /* synthetic */ String aRq;

    public gf(String string, Callable<Integer> callable) {
        super(string);
        this.aRp = callable;
    }

    @Override
    protected ga oU() {
        int n2 = this.aRp.call();
        if (n2 == 0) {
            return null;
        }
        return new fZ().g(aRq, n2).oV();
    }

    static {
        aRq = nL.h("EEiXlqo=", 1886297342);
    }
}

