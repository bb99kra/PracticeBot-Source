/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.h1;
import com.sheldera.practicebot.x.k0;

public class j0
implements h1 {
    private final int cd;
    private final double ce;

    public j0(int n2, double d2) {
        this.cd = n2;
        this.ce = d2;
    }

    @Override
    public void a(double[] dArray, double[] dArray2, long[] lArray) {
        for (int i2 = 0; i2 < this.cd; ++i2) {
            lArray[i2] = k0.e(dArray[i2] + this.ce);
            lArray[i2 + this.cd] = k0.e(dArray2[i2] + this.ce);
        }
    }

    @Override
    public void a(double[] dArray, int n2, double[] dArray2, int n3, long[] lArray) {
        for (int i2 = 0; i2 < this.cd; ++i2) {
            lArray[i2] = k0.e(dArray[n2 + i2] + this.ce);
            lArray[i2 + this.cd] = k0.e(dArray2[n3 + i2] + this.ce);
        }
    }

    @Override
    public void a(long[] lArray, double[] dArray, double[] dArray2) {
        for (int i2 = 0; i2 < this.cd; ++i2) {
            dArray[i2] = k0.g(lArray[i2]) - this.ce;
            dArray2[i2] = k0.g(lArray[i2 + this.cd]) - this.ce;
        }
    }
}

