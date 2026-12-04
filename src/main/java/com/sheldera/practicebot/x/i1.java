/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.h1;

public class i1
implements h1 {
    private final int bZ;
    private final double ca;
    private final double cc;

    public i1(int n2, double d2) {
        this.bZ = n2;
        this.ca = d2;
        this.cc = 1.0 / d2;
    }

    @Override
    public void a(double[] dArray, double[] dArray2, long[] lArray) {
        for (int i2 = 0; i2 < this.bZ; ++i2) {
            lArray[i2] = (long)(dArray[i2] * this.ca);
            lArray[i2 + this.bZ] = (long)(dArray2[i2] * this.ca);
        }
    }

    @Override
    public void a(double[] dArray, int n2, double[] dArray2, int n3, long[] lArray) {
        for (int i2 = 0; i2 < this.bZ; ++i2) {
            lArray[i2] = (long)(dArray[n2 + i2] * this.ca);
            lArray[i2 + this.bZ] = (long)(dArray2[n3 + i2] * this.ca);
        }
    }

    @Override
    public void a(long[] lArray, double[] dArray, double[] dArray2) {
        for (int i2 = 0; i2 < this.bZ; ++i2) {
            dArray[i2] = (double)lArray[i2] * this.cc;
            dArray2[i2] = (double)lArray[i2 + this.bZ] * this.cc;
        }
    }
}

