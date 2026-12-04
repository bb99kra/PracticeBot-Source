/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.ae;
import com.sheldera.practicebot.x.bu;
import com.sheldera.practicebot.x.d0;

class d1<T>
implements bu {
    private final ae<T> bU;

    private d1(ae<T> ae2) {
        this.bU = ae2;
    }

    @Override
    public boolean hasNext() {
        return this.bU.hasNext();
    }

    public long[] E() {
        return this.bU.ai();
    }

    @Override
    public void remove() {
        this.bU.remove();
    }

    @Override
    public boolean B() {
        return this.bU.hasNext();
    }

    @Override
    public long[] ai() {
        return this.bU.ai();
    }

    @Override
    public /* synthetic */ Object next() {
        return this.E();
    }

    /* synthetic */ d1(ae ae2, d0 d02) {
        this(ae2);
    }
}

