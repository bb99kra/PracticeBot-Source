/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.k0;

@FunctionalInterface
public interface B<R> {
    public static B<long[]> aH() {
        return lArray -> lArray;
    }

    public static B<double[]> aI() {
        return lArray -> B.p(lArray);
    }

    public R map(long[] var1);

    public static double[] p(long[] lArray) {
        double[] dArray = new double[lArray.length];
        for (int i2 = 0; i2 < dArray.length; ++i2) {
            dArray[i2] = k0.g(lArray[i2]);
        }
        return dArray;
    }
}

