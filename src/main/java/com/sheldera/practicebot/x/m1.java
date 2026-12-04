/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.aq;
import com.sheldera.practicebot.x.m0;
import java.util.Arrays;

public class m1 {
    private final int cI;
    private final int cJ;
    long[][][] cK;
    int[] cL;
    int[] cM;

    m1(int n2, int n3) {
        this.cI = n2;
        this.cJ = n3;
        this.cK = new long[n2 + 1][n3][];
        this.cL = new int[n2 + 1];
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    long[] w(int n2) {
        if (n2 == 0) {
            return m0.cz;
        }
        if (aq.j1) {
            if (n2 > this.cI) {
                return new long[n2];
            }
            m1 m12 = this;
            synchronized (m12) {
                int n3 = this.cL[n2];
                if (n3 > 0) {
                    int n4 = n2;
                    this.cL[n4] = this.cL[n4] - 1;
                    long[] lArray = this.cK[n2][n3 - 1];
                    Arrays.fill(lArray, 0L);
                    return lArray;
                }
            }
        }
        return new long[n2];
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    void o(long[] lArray) {
        if (aq.j1) {
            int n2 = lArray.length;
            if (n2 == 0 || n2 > this.cI) {
                return;
            }
            m1 m12 = this;
            synchronized (m12) {
                int n3 = this.cL[n2];
                if (n3 < this.cJ) {
                    this.cK[n2][n3] = lArray;
                    int n4 = n2;
                    this.cL[n4] = this.cL[n4] + 1;
                }
            }
        }
    }

    public String G() {
        String string = "";
        int n2 = 0;
        for (int i2 = 0; i2 < this.cL.length; ++i2) {
            string = string + "" + i2 + ":" + this.cL[i2] + " ";
            n2 += i2 * this.cL[i2];
        }
        return string;
    }
}

