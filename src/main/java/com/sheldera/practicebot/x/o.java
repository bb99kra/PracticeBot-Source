/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.k;
import com.sheldera.practicebot.x.k0;

public class o
implements k {
    public static final o af = new o();

    @Override
    public double a(long[] lArray, long[] lArray2) {
        double d2 = 0.0;
        for (int i2 = 0; i2 < lArray.length - 1; ++i2) {
            double d3 = k0.g(lArray[i2]) - k0.g(lArray2[i2]);
            d2 += d3 * d3;
        }
        return Math.sqrt(d2);
    }

    @Override
    public void a(double d2, long[] lArray, long[] lArray2, long[] lArray3) {
        for (int i2 = 0; i2 < lArray.length - 1; ++i2) {
            double d3 = k0.g(lArray[i2]);
            lArray2[i2] = k0.e(d3 - d2);
            lArray3[i2] = k0.e(d3 + d2);
        }
        lArray2[lArray2.length - 1] = Long.MIN_VALUE;
        lArray3[lArray3.length - 1] = Long.MAX_VALUE;
    }

    public String toString() {
        return this.getClass().getSimpleName();
    }
}

