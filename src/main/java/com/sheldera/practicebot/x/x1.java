/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.x0;
import java.util.Comparator;

class x1<C>
implements x0<C> {
    private final Comparator<C> dA;

    x1(Comparator<C> comparator) {
        this.dA = comparator;
    }

    @Override
    public boolean less(C c2, C c3) {
        return this.dA.compare(c2, c3) < 0;
    }
}

