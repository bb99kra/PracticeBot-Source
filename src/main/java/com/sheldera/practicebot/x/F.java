/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.E;
import com.sheldera.practicebot.x.aq;
import java.util.Arrays;

class F {
    private final int dS;
    private final int dT;
    Object[][][] dU;
    int[] cL;

    F(int n2, int n3) {
        this.dS = n2;
        this.dT = n3;
        this.dU = new Object[n2 + 1][n3][];
        this.cL = new int[n2 + 1];
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    Object[] an(int n2) {
        if (n2 == 0) {
            return E.aQ();
        }
        if (n2 > this.dS || !aq.j1) {
            return new Object[n2];
        }
        F f2 = this;
        synchronized (f2) {
            int n3 = this.cL[n2];
            if (n3 > 0) {
                int n4 = n2;
                this.cL[n4] = this.cL[n4] - 1;
                Object[] objectArray = this.dU[n2][n3 - 1];
                this.dU[n2][n3 - 1] = null;
                return objectArray;
            }
        }
        return new Object[n2];
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    void b(Object[] objectArray) {
        int n2 = objectArray.length;
        if (n2 == 0 || n2 > this.dS || !aq.j1) {
            return;
        }
        F f2 = this;
        synchronized (f2) {
            int n3 = this.cL[n2];
            if (n3 < this.dT) {
                Arrays.fill(objectArray, null);
                this.dU[n2][n3] = objectArray;
                int n4 = n2;
                this.cL[n4] = this.cL[n4] + 1;
            }
        }
    }
}

