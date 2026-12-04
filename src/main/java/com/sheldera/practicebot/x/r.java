/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.h1;
import com.sheldera.practicebot.x.q;
import java.util.Arrays;

public class r
implements q {
    private final h1 ai;
    private final double[] aj;
    private final double[] ak;

    public r(h1 h12, int n2) {
        this.ai = h12;
        this.aj = new double[n2];
        Arrays.fill(this.aj, Double.NEGATIVE_INFINITY);
        this.ak = new double[n2];
        Arrays.fill(this.ak, Double.POSITIVE_INFINITY);
    }

    @Override
    public double a(long[] lArray, long[] lArray2) {
        int n2 = lArray.length >> 1;
        double[] dArray = new double[n2];
        double[] dArray2 = new double[n2];
        double[] dArray3 = new double[n2];
        double[] dArray4 = new double[n2];
        this.ai.a(lArray, dArray, dArray2);
        this.ai.a(lArray2, dArray3, dArray4);
        double d2 = 0.0;
        for (int i2 = 0; i2 < n2; ++i2) {
            double d3 = dArray[i2] - dArray3[i2] + dArray2[i2] - dArray4[i2];
            d2 += (d3 /= 2.0) * d3;
        }
        return Math.sqrt(d2);
    }

    @Override
    public void a(double d2, long[] lArray, long[] lArray2, long[] lArray3) {
        int n2 = lArray.length >> 1;
        double[] dArray = new double[n2];
        double[] dArray2 = new double[n2];
        double[] dArray3 = new double[n2];
        double[] dArray4 = new double[n2];
        this.ai.a(lArray, dArray, dArray2);
        for (int i2 = 0; i2 < n2; ++i2) {
            double d3 = (dArray2[i2] + dArray[i2]) / 2.0;
            dArray3[i2] = d3 - d2;
            dArray4[i2] = d3 + d2;
        }
        this.ai.a(this.aj, dArray3, lArray2);
        this.ai.a(dArray4, this.ak, lArray3);
    }

    @Override
    public void a(long[] lArray, long[] lArray2, int n2, double[] dArray) {
        int n3;
        int n4;
        long l2 = 1L << n2 - 1;
        if (l2 < 0L) {
            return;
        }
        long[] lArray3 = new long[lArray2.length];
        long l3 = -1L << n2;
        long l4 = (l3 ^ 0xFFFFFFFFFFFFFFFFL) >> 1;
        for (n4 = 0; n4 < lArray2.length; ++n4) {
            long l5 = lArray2[n4] & l3;
            boolean bl2 = lArray[n4] > (l5 | l4);
            lArray3[n4] = l5 |= bl2 ? l4 : l2;
        }
        n4 = lArray.length >> 1;
        double[] dArray2 = new double[n4];
        double[] dArray3 = new double[n4];
        double[] dArray4 = new double[n4];
        double[] dArray5 = new double[n4];
        this.ai.a(lArray, dArray2, dArray3);
        this.ai.a(lArray3, dArray4, dArray5);
        for (n3 = 0; n3 < n4; ++n3) {
            double d2 = dArray2[n3] - dArray4[n3] + dArray3[n3] - dArray5[n3];
            dArray[n3] = (d2 /= 2.0) * d2;
        }
        Arrays.sort(dArray, 0, n4);
        for (n3 = 1; n3 < n4; ++n3) {
            int n5 = n3;
            dArray[n5] = dArray[n5] + dArray[n3 - 1];
        }
        for (n3 = 0; n3 < dArray.length; ++n3) {
            dArray[n3] = Math.sqrt(dArray[n3]);
        }
    }
}

