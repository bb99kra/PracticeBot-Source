/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.g1;

public class h0
implements g1 {
    @Override
    public void b(long[] lArray, long[] lArray2, long[] lArray3) {
        int n2 = lArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            lArray3[i2] = lArray[i2];
            lArray3[i2 + n2] = lArray2[i2];
        }
    }

    @Override
    public void c(long[] lArray, long[] lArray2, long[] lArray3) {
        int n2 = lArray2.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            lArray2[i2] = lArray[i2];
            lArray3[i2] = lArray[i2 + n2];
        }
    }
}

