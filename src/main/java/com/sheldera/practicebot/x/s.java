/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.h1;
import com.sheldera.practicebot.x.q;
import java.util.Arrays;

public class s
implements q {
    private final h1 al;
    private final double[] am;
    private final double[] an;

    public s(h1 h12, int n2) {
        this.al = h12;
        this.am = new double[n2];
        Arrays.fill(this.am, Double.NEGATIVE_INFINITY);
        this.an = new double[n2];
        Arrays.fill(this.an, Double.POSITIVE_INFINITY);
    }

    @Override
    public double a(long[] lArray, long[] lArray2) {
        double d2 = 0.0;
        double[] dArray = new double[lArray.length >> 1];
        double[] dArray2 = new double[lArray.length >> 1];
        double[] dArray3 = new double[lArray2.length >> 1];
        double[] dArray4 = new double[lArray2.length >> 1];
        this.al.a(lArray, dArray, dArray2);
        this.al.a(lArray2, dArray3, dArray4);
        for (int i2 = 0; i2 < dArray.length; ++i2) {
            double d3 = 0.0;
            if (dArray2[i2] < dArray3[i2]) {
                d3 = dArray3[i2] - dArray2[i2];
            } else if (dArray[i2] > dArray4[i2]) {
                d3 = dArray[i2] - dArray4[i2];
            }
            d2 += d3 * d3;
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
        this.al.a(lArray, dArray, dArray2);
        for (int i2 = 0; i2 < n2; ++i2) {
            dArray3[i2] = dArray[i2] - d2;
            dArray4[i2] = dArray2[i2] + d2;
        }
        this.al.a(this.am, dArray3, lArray2);
        this.al.a(dArray4, this.an, lArray3);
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
        this.al.a(lArray, dArray2, dArray3);
        this.al.a(lArray3, dArray4, dArray5);
        for (n3 = 0; n3 < n4; ++n3) {
            double d2 = 0.0;
            if (dArray3[n3] < dArray4[n3]) {
                d2 = dArray4[n3] - dArray3[n3];
            } else if (dArray2[n3] > dArray5[n3]) {
                d2 = dArray2[n3] - dArray5[n3];
            }
            dArray[n3] = d2 * d2;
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

