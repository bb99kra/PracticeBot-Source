/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.K;
import java.util.Arrays;

public final class D {
    private final int dE;
    public int dF;
    public int dG;
    public int dH;
    public int dI;
    public int dJ;
    public long dK;
    public int dL;
    public int[] dM;
    public int[] dN = new int[64];
    public int[] dO = new int[64];
    public int[] dP = new int[32];

    public D() {
        this(64);
    }

    public D(int n2) {
        this.dE = n2;
        this.dM = new int[n2];
    }

    public String toString() {
        K k2 = new K();
        k2.c("  nNodes = " + this.dF);
        k2.c("  avgNodeDepth = " + (double)this.dL / (double)this.dF);
        k2.c("  AHC=" + this.dG + "  NI=" + this.dI + "  nNtNodes=" + this.dH);
        double d2 = this.a(k2);
        k2.c("  avgPostLen = " + d2 + " (" + ((double)this.dE - d2) + ")");
        return k2.toString();
    }

    public String aK() {
        K k2 = new K();
        k2.c("  infixLen      = " + Arrays.toString(this.dN));
        k2.c("  nodeSizeLog   = " + Arrays.toString(this.dP));
        k2.c("  nodeDepthHist = " + Arrays.toString(this.dO));
        k2.c("  depthHist     = " + Arrays.toString(this.dM));
        return k2.toString();
    }

    public double a(K k2) {
        long l2 = 0L;
        int n2 = 0;
        for (int i2 = 0; i2 < this.dE; ++i2) {
            if (k2 != null) {
                // empty if block
            }
            l2 += (long)(this.dE - i2) * (long)this.dM[i2];
            n2 += this.dM[i2];
        }
        return (double)l2 / (double)n2;
    }

    public int aL() {
        return this.dF;
    }

    public int aM() {
        return this.dG;
    }

    public int aN() {
        return this.dH;
    }

    public int aO() {
        return this.dI;
    }

    public long aP() {
        return this.dK;
    }

    public int bo() {
        return this.dE;
    }
}

