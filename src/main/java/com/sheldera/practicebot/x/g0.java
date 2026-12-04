/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.f0;

public class g0
implements f0 {
    private final double bW;
    private final double bX;

    public g0(double d2) {
        this.bW = d2;
        this.bX = 1.0 / d2;
    }

    @Override
    public void a(double[] dArray, long[] lArray) {
        for (int i2 = 0; i2 < dArray.length; ++i2) {
            lArray[i2] = (long)(dArray[i2] * this.bW);
        }
    }

    @Override
    public void a(long[] lArray, double[] dArray) {
        for (int i2 = 0; i2 < lArray.length; ++i2) {
            dArray[i2] = (double)lArray[i2] * this.bX;
        }
    }

    @Override
    public long d(double d2) {
        return (long)(d2 * this.bW);
    }

    @Override
    public double f(long l2) {
        return (double)l2 * this.bX;
    }
}

