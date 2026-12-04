/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.k0;
import com.sheldera.practicebot.x.z1;

public interface A<T, R>
extends z1<T, R> {
    public static <T> A<T, long[]> aF() {
        return t2 -> t2.ae();
    }

    public static <T> A<T, double[]> aG() {
        return t2 -> A.p(t2.ae());
    }

    public static double[] p(long[] lArray) {
        double[] dArray = new double[lArray.length];
        for (int i2 = 0; i2 < dArray.length; ++i2) {
            dArray[i2] = k0.g(lArray[i2]);
        }
        return dArray;
    }
}

