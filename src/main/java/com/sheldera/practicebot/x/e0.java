/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.f0;
import com.sheldera.practicebot.x.k0;
import java.util.Arrays;

public class e0
implements f0 {
    private double[] bV;

    public e0(double[] dArray) {
        this.bV = Arrays.copyOf(dArray, dArray.length);
    }

    @Override
    public void a(double[] dArray, long[] lArray) {
        for (int i2 = 0; i2 < dArray.length; ++i2) {
            lArray[i2] = k0.e(dArray[i2] + this.bV[i2]);
        }
    }

    @Override
    public void a(long[] lArray, double[] dArray) {
        for (int i2 = 0; i2 < lArray.length; ++i2) {
            dArray[i2] = k0.g(lArray[i2]) - this.bV[i2];
        }
    }

    public double r(int n2) {
        if (n2 < 0 || n2 >= this.bV.length) {
            throw new IllegalArgumentException("Supplied dim is out of bounds");
        }
        return this.bV[n2];
    }

    @Override
    public long d(double d2) {
        throw new UnsupportedOperationException();
    }

    @Override
    public double f(long l2) {
        throw new UnsupportedOperationException();
    }
}

