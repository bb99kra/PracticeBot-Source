/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import java.util.Arrays;

public class by {
    private final double[] bK;
    private final double[] bL;

    public by(double[] dArray, double[] dArray2) {
        this.bK = dArray;
        this.bL = dArray2;
    }

    public by(double[] dArray) {
        int n2 = dArray.length >> 1;
        this.bK = new double[n2];
        this.bL = new double[n2];
        System.arraycopy(dArray, 0, this.bK, 0, n2);
        System.arraycopy(dArray, n2, this.bL, 0, n2);
    }

    public double[] u1() {
        return this.bK;
    }

    public double[] v0() {
        return this.bL;
    }

    public boolean equals(Object object) {
        if (object == null || !(object instanceof by)) {
            return false;
        }
        by by2 = (by)object;
        return Arrays.equals(this.bK, by2.bK) && Arrays.equals(this.bL, by2.bL);
    }

    public int hashCode() {
        return Arrays.hashCode(this.bK) ^ Arrays.hashCode(this.bL);
    }

    public String toString() {
        return "{" + Arrays.toString(this.bK) + "," + Arrays.toString(this.bL) + "}";
    }
}

