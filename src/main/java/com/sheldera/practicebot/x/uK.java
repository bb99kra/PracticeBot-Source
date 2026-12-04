/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.nM;

public final class uK {
    private final boolean drj;
    private final int drk;
    private final int drl;
    private final int drm;
    private final int drn;
    private final boolean dro;
    private final boolean drp;
    private final boolean drq;
    private final boolean drr;
    private final boolean drs;
    private final boolean drt;
    private final boolean dru;
    private final boolean drv;
    private final boolean drw;
    private final boolean drx;
    private final boolean dry;
    private final boolean drz;
    private final boolean drA;
    private final int drB;
    private final int drC;
    private final int drD;
    private final int drE;
    private final int drF;
    private final int drG;
    private final int drH;
    private final int drI;
    private final int drJ;
    private final boolean drK;
    private final boolean drL;
    private final int drM;

    public static uK Pb() {
        return new uK(true, 3, 2, nM.bJ(3), nM.bK(3), true, true, true, true, true, true, true, true, true, true, true, true, true, 55, 62, 82, 45, 30, 45, 35, 40, 94, true, true, 80);
    }

    public uK(boolean bl2, int n2, int n3, int n4, int n5, boolean bl3, boolean bl4, boolean bl5, boolean bl6, boolean bl7, boolean bl8) {
        this(bl2, n2, n3, n4, n5, bl3, bl4, bl5, bl6, bl7, bl8, true, true, true, true, bl4, true, true, 55, 62, 82, 45, 30, 45, 35, 40, 94, true, true, 80);
    }

    public uK(boolean bl2, int n2, int n3, int n4, int n5, boolean bl3, boolean bl4, boolean bl5, boolean bl6, boolean bl7, boolean bl8, boolean bl9, boolean bl10, boolean bl11, boolean bl12, boolean bl13, boolean bl14, boolean bl15, int n6, int n7, int n8, int n9, int n10, int n11, int n12, int n13, int n14, boolean bl16, boolean bl17, int n15) {
        this.drj = true;
        this.drk = Math.max(0, Math.min(3, n2));
        this.drl = Math.max(0, Math.min(3, n3));
        this.drm = uK.bX(n4);
        this.drn = uK.bX(n5);
        this.dro = bl3;
        this.drp = bl4;
        this.drq = bl5;
        this.drr = bl6;
        this.drs = bl7;
        this.drt = bl8;
        this.dru = bl9;
        this.drv = bl10;
        this.drw = bl11;
        this.drx = bl12;
        this.dry = bl4 && bl13;
        this.drz = bl14;
        this.drA = bl15;
        this.drB = uK.bX(n6);
        this.drC = uK.bX(n7);
        this.drD = uK.bX(n8);
        this.drE = uK.bX(n9);
        this.drF = uK.bX(n10);
        this.drG = uK.bX(n11);
        this.drH = uK.bX(n12);
        this.drI = uK.bX(n13);
        this.drJ = uK.bX(n14);
        this.drK = bl16;
        this.drL = bl17;
        this.drM = uK.bX(n15);
    }

    public uK(uK uK2) {
        uK uK3 = uK2 == null ? uK.Pb() : uK2;
        this.drj = true;
        this.drk = uK3.drk;
        this.drl = uK3.drl;
        this.drm = uK3.drm;
        this.drn = uK3.drn;
        this.dro = uK3.dro;
        this.drp = uK3.drp;
        this.drq = uK3.drq;
        this.drr = uK3.drr;
        this.drs = uK3.drs;
        this.drt = uK3.drt;
        this.dru = uK3.dru;
        this.drv = uK3.drv;
        this.drw = uK3.drw;
        this.drx = uK3.drx;
        this.dry = uK3.dry;
        this.drz = uK3.drz;
        this.drA = uK3.drA;
        this.drB = uK3.drB;
        this.drC = uK3.drC;
        this.drD = uK3.drD;
        this.drE = uK3.drE;
        this.drF = uK3.drF;
        this.drG = uK3.drG;
        this.drH = uK3.drH;
        this.drI = uK3.drI;
        this.drJ = uK3.drJ;
        this.drK = uK3.drK;
        this.drL = uK3.drL;
        this.drM = uK3.drM;
    }

    public boolean isEnabled() {
        return this.drj;
    }

    public int Pc() {
        return this.drk;
    }

    public int Pd() {
        return this.drl;
    }

    public int Pe() {
        return this.drm;
    }

    public int Pf() {
        return this.drn;
    }

    public boolean Pg() {
        return this.dro;
    }

    public boolean Hx() {
        return this.drp;
    }

    public boolean Ph() {
        return this.drq;
    }

    public boolean Pi() {
        return this.drr;
    }

    public boolean Pj() {
        return this.drs;
    }

    public boolean Pk() {
        return this.drt;
    }

    public boolean Pl() {
        return this.dru;
    }

    public boolean Pm() {
        return this.drv;
    }

    public boolean Pn() {
        return this.drw;
    }

    public boolean Po() {
        return this.drx;
    }

    public boolean Pp() {
        return this.dry;
    }

    public boolean Pq() {
        return this.drz;
    }

    public boolean Pr() {
        return this.drA;
    }

    public boolean Ps() {
        return this.dro;
    }

    public int Pt() {
        return this.drB;
    }

    public int Pu() {
        return this.drC;
    }

    public int Pv() {
        return this.drD;
    }

    public int Pw() {
        return this.drE;
    }

    public int Px() {
        return this.drF;
    }

    public int Py() {
        return this.drG;
    }

    public int Pz() {
        return this.drH;
    }

    public int PA() {
        return this.drI;
    }

    public int PB() {
        return this.drJ;
    }

    public boolean PC() {
        return this.drK;
    }

    public boolean PD() {
        return this.drL;
    }

    public int PE() {
        return this.drM;
    }

    private static int bX(int n2) {
        return Math.max(0, Math.min(100, n2));
    }
}

