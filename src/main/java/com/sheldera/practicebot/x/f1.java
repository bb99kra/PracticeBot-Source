/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.f0;
import com.sheldera.practicebot.x.k0;

public class f1
implements f0 {
    @Override
    public void a(double[] dArray, long[] lArray) {
        for (int i2 = 0; i2 < dArray.length; ++i2) {
            lArray[i2] = k0.e(dArray[i2]);
        }
    }

    @Override
    public void a(long[] lArray, double[] dArray) {
        for (int i2 = 0; i2 < dArray.length; ++i2) {
            dArray[i2] = k0.g(lArray[i2]);
        }
    }

    @Override
    public long d(double d2) {
        return k0.e(d2);
    }

    @Override
    public double f(long l2) {
        return k0.g(l2);
    }
}

