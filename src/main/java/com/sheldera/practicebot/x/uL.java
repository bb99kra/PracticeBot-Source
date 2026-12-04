/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

public final class uL {
    private final boolean drN;
    private final boolean drO;
    private final boolean drP;
    private final boolean drQ;
    private final boolean drR;
    private final boolean drS;
    private final int drT;
    private final int drU;
    private final int drV;
    private final int drW;
    private final boolean drX;
    private final double drY;
    private final int drZ;

    public uL(boolean bl2, boolean bl3, boolean bl4, boolean bl5, boolean bl6, boolean bl7, int n2, int n3, int n4, int n5) {
        this(bl2, bl3, bl4, bl5, bl6, bl7, n2, n3, n4, n5, true, 4.5, 2);
    }

    public uL(boolean bl2, boolean bl3, boolean bl4, boolean bl5, boolean bl6, boolean bl7, int n2, int n3, int n4, int n5, boolean bl8, double d2, int n6) {
        this.drN = bl2;
        this.drO = bl3;
        this.drP = bl4;
        this.drQ = bl5;
        this.drR = bl6;
        this.drS = bl7;
        this.drT = n2;
        this.drU = n3;
        this.drV = n4;
        this.drW = n5;
        this.drX = bl8;
        this.drY = Math.max(1.0, Math.min(10.0, (double)Math.round(d2 * 2.0) / 2.0));
        this.drZ = Math.max(0, Math.min(3, n6));
    }

    public uL(uL uL2) {
        this(uL2.drN, uL2.drO, uL2.drP, uL2.drQ, uL2.drR, uL2.drS, uL2.drT, uL2.drU, uL2.drV, uL2.drW, uL2.drX, uL2.drY, uL2.drZ);
    }

    public boolean PF() {
        return this.drN;
    }

    public boolean PG() {
        return this.drO;
    }

    public boolean PH() {
        return this.drP;
    }

    public boolean PI() {
        return this.drQ;
    }

    public boolean PJ() {
        return this.drR;
    }

    public boolean PK() {
        return this.drS;
    }

    public int PL() {
        return this.drT;
    }

    public int Pd() {
        return this.drU;
    }

    public int PM() {
        return this.drV;
    }

    public int PN() {
        return this.drW;
    }

    public boolean PO() {
        return this.drX;
    }

    public double PP() {
        return this.drY;
    }

    public int PQ() {
        return this.drZ;
    }
}

