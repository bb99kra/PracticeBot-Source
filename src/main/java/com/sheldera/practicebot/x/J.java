/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.I;
import com.sheldera.practicebot.x.aq;
import java.util.Arrays;

class J {
    private final int ec;
    private final int ed;
    long[][][] cK;
    int[] cL;

    J(int n2, int n3) {
        this.ec = n2;
        this.ed = n3;
        this.cK = new long[n2 + 1][n3][];
        this.cL = new int[n2 + 1];
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    long[] w(int n2) {
        if (n2 == 0) {
            return I.aS();
        }
        if (n2 > this.ec || !aq.j1) {
            return new long[n2];
        }
        J j2 = this;
        synchronized (j2) {
            int n3 = this.cL[n2];
            if (n3 > 0) {
                int n4 = n2;
                this.cL[n4] = this.cL[n4] - 1;
                long[] lArray = this.cK[n2][n3 - 1];
                Arrays.fill(lArray, 0L);
                return lArray;
            }
        }
        return new long[n2];
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    synchronized void o(long[] lArray) {
        int n2 = lArray.length;
        if (n2 == 0 || n2 > this.ec || !aq.j1) {
            return;
        }
        J j2 = this;
        synchronized (j2) {
            int n3 = this.cL[n2];
            if (n3 < this.ed) {
                this.cK[n2][n3] = lArray;
                int n4 = n2;
                this.cL[n4] = this.cL[n4] + 1;
            }
        }
    }
}

