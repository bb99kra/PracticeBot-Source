/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.t;
import java.util.Comparator;

public final class u<T>
implements Comparator<t<T>> {
    private final long[] ap;

    public u(long[] lArray) {
        this.ap = lArray;
    }

    public int a(t<T> t2, t<T> t3) {
        double d2 = this.i(t.a(t2)) - this.i(t.a(t3));
        return d2 > 0.0 ? 1 : (d2 < 0.0 ? -1 : 0);
    }

    private final double i(long[] lArray) {
        double d2 = 0.0;
        for (int i2 = 0; i2 < this.ap.length; ++i2) {
            double d3 = lArray[i2] - this.ap[i2];
            d2 += d3 * d3;
        }
        return d2;
    }

    @Override
    public /* synthetic */ int compare(Object object, Object object2) {
        return this.a((t)object, (t)object2);
    }
}

