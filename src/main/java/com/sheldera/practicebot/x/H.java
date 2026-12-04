/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.G;
import com.sheldera.practicebot.x.aq;
import java.util.Arrays;

class H {
    private final int dX;
    private final int dY;
    byte[][][] dZ;
    int[] cL;

    H(int n2, int n3) {
        this.dX = n2;
        this.dY = n3;
        this.dZ = new byte[n2 + 1][n3][];
        this.cL = new int[n2 + 1];
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    byte[] ap(int n2) {
        if (n2 == 0) {
            return G.aR();
        }
        if (n2 > this.dX || !aq.j1) {
            return new byte[n2];
        }
        H h2 = this;
        synchronized (h2) {
            int n3 = this.cL[n2];
            if (n3 > 0) {
                int n4 = n2;
                this.cL[n4] = this.cL[n4] - 1;
                byte[] byArray = this.dZ[n2][n3 - 1];
                Arrays.fill(byArray, (byte)0);
                return byArray;
            }
        }
        return new byte[n2];
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    synchronized void c(byte[] byArray) {
        int n2 = byArray.length;
        if (n2 == 0 || n2 > this.dX || !aq.j1) {
            return;
        }
        H h2 = this;
        synchronized (h2) {
            int n3 = this.cL[n2];
            if (n3 < this.dY) {
                this.dZ[n2][n3] = byArray;
                int n4 = n2;
                this.cL[n4] = this.cL[n4] + 1;
            }
        }
    }
}

