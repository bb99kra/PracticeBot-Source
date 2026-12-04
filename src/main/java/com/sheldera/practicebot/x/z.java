/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.k;
import com.sheldera.practicebot.x.y;

public class z
implements y {
    private static final long av = 1L;
    private long[] aw;
    private k ax;
    private double ay;

    public void a(long[] lArray, k k2, double d2) {
        this.aw = lArray;
        this.ax = k2;
        this.ay = d2;
    }

    public void c(double d2) {
        this.ay = d2;
    }

    @Override
    public boolean j(long[] lArray) {
        return this.ax.a(this.aw, lArray) <= this.ay;
    }

    @Override
    public boolean a(int n2, long[] lArray) {
        long l2 = -1L << n2;
        long l3 = l2 ^ 0xFFFFFFFFFFFFFFFFL;
        long[] lArray2 = new long[lArray.length];
        for (int i2 = 0; i2 < lArray2.length; ++i2) {
            long l4 = lArray[i2] & l2;
            long l5 = lArray[i2] | l3;
            lArray2[i2] = l4 > this.aw[i2] ? l4 : (l5 < this.aw[i2] ? l5 : this.aw[i2]);
        }
        return this.ax.a(this.aw, lArray2) <= this.ay;
    }

    public k bd() {
        return this.ax;
    }

    public long[] be() {
        return this.aw;
    }

    public double bf() {
        return this.ay;
    }
}

