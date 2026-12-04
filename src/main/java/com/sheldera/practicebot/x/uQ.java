/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.nM;

public final class uQ {
    private final boolean dsR;
    private final int dsS;
    private final int dsT;
    private final int dsU;
    private final int dsV;
    private final int dsW;
    private final int dsX;
    private final boolean dsY;
    private final boolean dsZ;
    private final boolean dta;
    private final boolean dtb;
    private final boolean dtc;
    private final boolean dtd;
    private final boolean dte;
    private final boolean dtf;
    private final boolean dtg;
    private final boolean dth;
    private final int dti;
    private final boolean dtj;

    public static uQ PW() {
        return new uQ(true, 2, 2, nM.bY(2), nM.bZ(2), nM.ca(2), nM.cb(2), true, true, true, true, true, true, true, true, true, true, 15, false);
    }

    public uQ(boolean bl2, int n2, int n3, int n4, int n5, int n6, int n7, boolean bl3, boolean bl4, boolean bl5, boolean bl6, boolean bl7, boolean bl8, boolean bl9, boolean bl10, boolean bl11, boolean bl12, int n8, boolean bl13) {
        this.dsR = true;
        this.dsS = Math.max(0, Math.min(3, n2));
        this.dsT = Math.max(0, Math.min(3, n3));
        this.dsU = uQ.bX(n4);
        this.dsV = uQ.bX(n5);
        this.dsW = uQ.bX(n6);
        this.dsX = uQ.bX(n7);
        this.dsY = bl3;
        this.dsZ = bl4;
        this.dta = bl5;
        this.dtb = bl6;
        this.dtc = bl7;
        this.dtd = bl8;
        this.dte = bl9;
        this.dtf = bl10;
        this.dtg = bl11;
        this.dth = bl12;
        this.dti = Math.max(0, Math.min(100, n8));
        this.dtj = bl13;
    }

    public uQ(uQ uQ2) {
        uQ uQ3 = uQ2 == null ? uQ.PW() : uQ2;
        this.dsR = uQ3.dsR;
        this.dsS = uQ3.dsS;
        this.dsT = uQ3.dsT;
        this.dsU = uQ3.dsU;
        this.dsV = uQ3.dsV;
        this.dsW = uQ3.dsW;
        this.dsX = uQ3.dsX;
        this.dsY = uQ3.dsY;
        this.dsZ = uQ3.dsZ;
        this.dta = uQ3.dta;
        this.dtb = uQ3.dtb;
        this.dtc = uQ3.dtc;
        this.dtd = uQ3.dtd;
        this.dte = uQ3.dte;
        this.dtf = uQ3.dtf;
        this.dtg = uQ3.dtg;
        this.dth = uQ3.dth;
        this.dti = uQ3.dti;
        this.dtj = uQ3.dtj;
    }

    public boolean isEnabled() {
        return this.dsR;
    }

    public int Pc() {
        return this.dsS;
    }

    public int Pd() {
        return this.dsT;
    }

    public int PX() {
        return this.dsU;
    }

    public int PY() {
        return this.dsV;
    }

    public int PZ() {
        return this.dsW;
    }

    public int Qa() {
        return this.dsX;
    }

    public boolean Qb() {
        return this.dsY;
    }

    public boolean Hx() {
        return this.dsZ;
    }

    public boolean Qc() {
        return this.dta;
    }

    public boolean Qd() {
        return this.dtb;
    }

    public boolean Qe() {
        return this.dtc;
    }

    public boolean Ph() {
        return this.dtd;
    }

    public boolean Qf() {
        return this.dte;
    }

    public boolean Qg() {
        return this.dtf;
    }

    public boolean Qh() {
        return this.dtg;
    }

    public boolean Qi() {
        return this.dth;
    }

    public int Qj() {
        return this.dti;
    }

    public boolean Qk() {
        return this.dtj;
    }

    private static int bX(int n2) {
        return Math.max(0, Math.min(100, n2));
    }
}

