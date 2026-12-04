/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.u1;
import java.util.Comparator;

class v0<C>
implements u1<C> {
    private final Comparator<C> dx;

    v0(Comparator<C> comparator) {
        this.dx = comparator;
    }

    @Override
    public boolean less(C c2, C c3) {
        return this.dx.compare(c2, c3) < 0;
    }
}

