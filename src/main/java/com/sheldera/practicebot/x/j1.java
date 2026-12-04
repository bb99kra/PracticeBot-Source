/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.h1;

public class j1
implements h1 {
    private final int cf;
    private final double cg;
    private final double ch;
    private final double ci;

    public j1(int n2, double d2, double d3) {
        this.cf = n2;
        this.cg = d2;
        this.ch = 1.0 / d2;
        this.ci = d3;
    }

    @Override
    public void a(double[] dArray, double[] dArray2, long[] lArray) {
        for (int i2 = 0; i2 < this.cf; ++i2) {
            lArray[i2] = (long)((dArray[i2] + this.ci) * this.cg);
            lArray[i2 + this.cf] = (long)((dArray2[i2] + this.ci) * this.cg);
        }
    }

    @Override
    public void a(double[] dArray, int n2, double[] dArray2, int n3, long[] lArray) {
        for (int i2 = 0; i2 < this.cf; ++i2) {
            lArray[i2] = (long)((dArray[n2 + i2] + this.ci) * this.cg);
            lArray[i2 + this.cf] = (long)((dArray2[n3 + i2] + this.ci) * this.cg);
        }
    }

    @Override
    public void a(long[] lArray, double[] dArray, double[] dArray2) {
        for (int i2 = 0; i2 < this.cf; ++i2) {
            dArray[i2] = (double)lArray[i2] * this.ch - this.ci;
            dArray2[i2] = (double)lArray[i2 + this.cf] * this.ch - this.ci;
        }
    }
}

