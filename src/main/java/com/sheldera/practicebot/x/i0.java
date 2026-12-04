/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.h1;
import com.sheldera.practicebot.x.k0;

public class i0
implements h1 {
    private final int bY;

    public i0(int n2) {
        this.bY = n2;
    }

    @Override
    public void a(double[] dArray, double[] dArray2, long[] lArray) {
        int n2 = dArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            lArray[i2] = k0.e(dArray[i2]);
            lArray[i2 + n2] = k0.e(dArray2[i2]);
        }
    }

    @Override
    public void a(double[] dArray, int n2, double[] dArray2, int n3, long[] lArray) {
        for (int i2 = 0; i2 < this.bY; ++i2) {
            lArray[i2] = k0.e(dArray[n2 + i2]);
            lArray[i2 + this.bY] = k0.e(dArray2[n3 + i2]);
        }
    }

    @Override
    public void a(long[] lArray, double[] dArray, double[] dArray2) {
        int n2 = dArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            dArray[i2] = k0.g(lArray[i2]);
            dArray2[i2] = k0.g(lArray[i2 + n2]);
        }
    }
}

