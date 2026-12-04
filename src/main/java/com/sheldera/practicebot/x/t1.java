/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.t0;
import java.util.Comparator;

class t1<C>
implements t0<C> {
    private final Comparator<C> du;

    t1(Comparator<C> comparator) {
        this.du = comparator;
    }

    @Override
    public boolean less(C c2, C c3) {
        return this.du.compare(c2, c3) < 0;
    }
}

