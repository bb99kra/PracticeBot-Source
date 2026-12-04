/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.dM;
import com.sheldera.practicebot.x.v;
import java.util.Comparator;

class dN
implements Comparator<v<?>> {
    private dN() {
    }

    public int c(v<?> v2, v<?> v3) {
        double d2;
        double d3 = v2.bb();
        return d3 < (d2 = v3.bb()) ? -1 : (d3 > d2 ? 1 : 0);
    }

    @Override
    public /* synthetic */ int compare(Object object, Object object2) {
        return this.c((v)object, (v)object2);
    }

    /* synthetic */ dN(dM dM2) {
        this();
    }
}

