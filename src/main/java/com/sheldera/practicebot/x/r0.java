/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.q1;
import java.util.Comparator;

class r0<C>
implements q1<C> {
    private final Comparator<C> dp;

    r0(Comparator<C> comparator) {
        this.dp = comparator;
    }

    @Override
    public boolean less(C c2, C c3) {
        return this.dp.compare(c2, c3) < 0;
    }
}

