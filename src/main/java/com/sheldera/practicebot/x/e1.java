/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.e0;
import java.util.Arrays;

public class e1 {
    public static e0 a(double[][] dArray) {
        int n2 = dArray.length;
        int n3 = dArray[0].length;
        double[] dArray2 = new double[n3];
        double[] dArray3 = new double[n3];
        Arrays.fill(dArray2, Double.MAX_VALUE);
        Arrays.fill(dArray3, -1.7976931348623157E308);
        for (int i2 = 0; i2 < n2; ++i2) {
            double[] dArray4 = dArray[i2];
            for (int i3 = 0; i3 < n3; ++i3) {
                dArray2[i3] = dArray4[i3] < dArray2[i3] ? dArray4[i3] : dArray2[i3];
                dArray3[i3] = dArray4[i3] > dArray3[i3] ? dArray4[i3] : dArray3[i3];
            }
        }
        double[] dArray5 = new double[n3];
        for (int i4 = 0; i4 < n3; ++i4) {
            dArray5[i4] = e1.a(dArray2[i4], dArray3[i4]);
        }
        return new e0(dArray5);
    }

    public static e0 a(double[] dArray, int n2) {
        int n3;
        int n4 = dArray.length / n2;
        double[] dArray2 = new double[n2];
        double[] dArray3 = new double[n2];
        Arrays.fill(dArray2, Double.MAX_VALUE);
        Arrays.fill(dArray3, -1.7976931348623157E308);
        for (int i2 = 0; i2 < n4; ++i2) {
            n3 = i2 * n2;
            for (int i3 = 0; i3 < n2; ++i3) {
                dArray2[i3] = dArray[i3 + n3] < dArray2[i3] ? dArray[i3 + n3] : dArray2[i3];
                dArray3[i3] = dArray[i3 + n3] > dArray3[i3] ? dArray[i3 + n3] : dArray3[i3];
            }
        }
        double[] dArray4 = new double[n2];
        for (n3 = 0; n3 < n2; ++n3) {
            dArray4[n3] = e1.a(dArray2[n3], dArray3[n3]);
        }
        return new e0(dArray4);
    }

    private static double a(double d2, double d3) {
        double d4 = 1.0001;
        double d5 = (d3 *= d3 > 0.0 ? d4 : 1.0 / d4) - (d2 *= d2 > 0.0 ? 1.0 / d4 : d4);
        if (d2 > 0.0 && d5 < d2) {
            d5 = d2;
        } else if (d3 < 0.0 && d3 < -d5) {
            d5 = -d3;
        }
        if (d5 == 0.0) {
            return 0.0;
        }
        double d6 = Math.abs(d5 - 1.0) < 1.0E-4 ? Math.log1p(d5 - 1.0) / Math.log(2.0) : Math.log(d5) / Math.log(2.0);
        d6 = Math.ceil(d6);
        double d7 = Math.pow(2.0, d6);
        if (d3 <= 0.0) {
            return -d7 - d3;
        }
        if (d7 < d2) {
            // empty if block
        }
        return d7 - d2;
    }
}

