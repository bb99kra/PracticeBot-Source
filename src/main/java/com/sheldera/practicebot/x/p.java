/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.f0;
import com.sheldera.practicebot.x.f1;
import com.sheldera.practicebot.x.k;
import java.util.Arrays;

public class p
implements k {
    public static final k ag = new p(new f1());
    private final f0 ah;

    public p(f0 f02) {
        this.ah = f02;
    }

    @Override
    public double a(long[] lArray, long[] lArray2) {
        double d2 = 0.0;
        double[] dArray = new double[lArray.length];
        double[] dArray2 = new double[lArray2.length];
        this.ah.a(lArray, dArray);
        this.ah.a(lArray2, dArray2);
        for (int i2 = 0; i2 < lArray.length; ++i2) {
            double d3 = dArray[i2] - dArray2[i2];
            d2 += d3 * d3;
        }
        return Math.sqrt(d2);
    }

    @Override
    public void a(double d2, long[] lArray, long[] lArray2, long[] lArray3) {
        double[] dArray = new double[lArray.length];
        double[] dArray2 = new double[lArray2.length];
        double[] dArray3 = new double[lArray3.length];
        this.ah.a(lArray, dArray);
        for (int i2 = 0; i2 < lArray.length; ++i2) {
            dArray2[i2] = dArray[i2] - d2;
            dArray3[i2] = dArray[i2] + d2;
        }
        this.ah.a(dArray2, lArray2);
        this.ah.a(dArray3, lArray3);
    }

    @Override
    public void a(long[] lArray, long[] lArray2, int n2, double[] dArray) {
        int n3;
        long l2 = 1L << n2 - 1;
        if (l2 < 0L) {
            return;
        }
        long l3 = -1L << n2;
        long l4 = (l3 ^ 0xFFFFFFFFFFFFFFFFL) >> 1;
        for (n3 = 0; n3 < lArray2.length; ++n3) {
            long l5 = lArray2[n3] & l3;
            boolean bl2 = lArray[n3] > (l5 | l4);
            double d2 = this.ah.f(l5 |= bl2 ? l4 : l2) - this.ah.f(lArray[n3]);
            dArray[n3] = d2 * d2;
        }
        Arrays.sort(dArray);
        for (n3 = 1; n3 < dArray.length; ++n3) {
            int n4 = n3;
            dArray[n4] = dArray[n4] + dArray[n3 - 1];
        }
        for (n3 = 0; n3 < dArray.length; ++n3) {
            dArray[n3] = Math.sqrt(dArray[n3]);
        }
    }
}

