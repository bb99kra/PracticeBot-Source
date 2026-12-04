/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.fX;
import com.sheldera.practicebot.x.fZ;
import com.sheldera.practicebot.x.ga;
import com.sheldera.practicebot.x.nL;
import java.util.concurrent.Callable;

public class ge
extends fX {
    private final Callable<String> aRn;
    private static final /* synthetic */ String aRo;

    public ge(String string, Callable<String> callable) {
        super(string);
        this.aRn = callable;
    }

    @Override
    protected ga oU() {
        String string = this.aRn.call();
        if (string == null || string.isEmpty()) {
            return null;
        }
        return new fZ().s(aRo, string).oV();
    }

    static {
        aRo = nL.h("Fz1NiR4=", 1191195719);
    }
}

