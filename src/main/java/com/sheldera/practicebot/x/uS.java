/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.nM;

public final class uS {
    private final boolean dtk;
    private final int dtl;
    private final int dtm;
    private final int dtn;
    private final boolean dto;
    private final boolean dtp;
    private final boolean dtq;
    private final boolean dtr;
    private final boolean dts;
    private final boolean dtt;
    private final boolean dtu;
    private final boolean dtv;
    private final int dtw;
    private final int dtx;
    private final int dty;
    private final int dtz;
    private final int dtA;
    private final boolean dtB;
    private final boolean dtC;
    private final boolean dtD;
    private final boolean dtE;

    public static uS Ql() {
        return new uS(true, 3, 2, nM.bT(3), true, true, true, true, true, true, true, true, 85, 90, 0, 94, 60, true, true, true, true);
    }

    public uS(boolean bl2, int n2, int n3, int n4, boolean bl3, boolean bl4, boolean bl5, boolean bl6, boolean bl7, boolean bl8, boolean bl9, boolean bl10) {
        this(bl2, n2, n3, n4, bl3, bl4, bl5, bl6, bl7, bl8, bl9, bl10, 85, 90, 0, 94, 60, true, true, true, true);
    }

    public uS(boolean bl2, int n2, int n3, int n4, boolean bl3, boolean bl4, boolean bl5, boolean bl6, boolean bl7, boolean bl8, boolean bl9, boolean bl10, int n5, int n6, int n7, int n8, boolean bl11, boolean bl12) {
        this(bl2, n2, n3, n4, bl3, bl4, bl5, bl6, bl7, bl8, bl9, bl10, n5, n6, n7, 94, n8, bl11, bl12, true, true);
    }

    public uS(boolean bl2, int n2, int n3, int n4, boolean bl3, boolean bl4, boolean bl5, boolean bl6, boolean bl7, boolean bl8, boolean bl9, boolean bl10, int n5, int n6, int n7, int n8, int n9, boolean bl11, boolean bl12) {
        this(bl2, n2, n3, n4, bl3, bl4, bl5, bl6, bl7, bl8, bl9, bl10, n5, n6, n7, n8, n9, bl11, bl12, true, true);
    }

    public uS(boolean bl2, int n2, int n3, int n4, boolean bl3, boolean bl4, boolean bl5, boolean bl6, boolean bl7, boolean bl8, boolean bl9, boolean bl10, int n5, int n6, int n7, int n8, int n9, boolean bl11, boolean bl12, boolean bl13) {
        this(bl2, n2, n3, n4, bl3, bl4, bl5, bl6, bl7, bl8, bl9, bl10, n5, n6, n7, n8, n9, bl11, bl12, bl13, true);
    }

    public uS(boolean bl2, int n2, int n3, int n4, boolean bl3, boolean bl4, boolean bl5, boolean bl6, boolean bl7, boolean bl8, boolean bl9, boolean bl10, int n5, int n6, int n7, int n8, int n9, boolean bl11, boolean bl12, boolean bl13, boolean bl14) {
        this.dtk = true;
        this.dtl = Math.max(0, Math.min(3, n2));
        this.dtm = Math.max(0, Math.min(3, n3));
        this.dtn = uS.bX(n4);
        this.dto = bl3;
        this.dtp = bl4;
        this.dtq = bl5;
        this.dtr = bl6;
        this.dts = bl7;
        this.dtt = bl8;
        this.dtu = bl9;
        this.dtv = bl10 && bl9;
        this.dtw = uS.bX(n5);
        this.dtx = uS.bX(n6);
        this.dty = 0;
        this.dtz = uS.bX(n8);
        this.dtA = uS.bX(n9);
        this.dtB = bl11;
        this.dtC = bl12;
        this.dtD = bl13;
        this.dtE = bl14;
    }

    public uS(uS uS2) {
        uS uS3 = uS2 == null ? uS.Ql() : uS2;
        this.dtk = true;
        this.dtl = uS3.dtl;
        this.dtm = uS3.dtm;
        this.dtn = uS3.dtn;
        this.dto = uS3.dto;
        this.dtp = uS3.dtp;
        this.dtq = uS3.dtq;
        this.dtr = uS3.dtr;
        this.dts = uS3.dts;
        this.dtt = uS3.dtt;
        this.dtu = uS3.dtu;
        this.dtv = uS3.dtv;
        this.dtw = uS3.dtw;
        this.dtx = uS3.dtx;
        this.dty = 0;
        this.dtz = uS3.dtz;
        this.dtA = uS3.dtA;
        this.dtB = uS3.dtB;
        this.dtC = uS3.dtC;
        this.dtD = uS3.dtD;
        this.dtE = uS3.dtE;
    }

    public boolean isEnabled() {
        return this.dtk;
    }

    public int Pc() {
        return this.dtl;
    }

    public int Pd() {
        return this.dtm;
    }

    public int Qm() {
        return this.dtn;
    }

    public boolean Qn() {
        return this.dto;
    }

    public boolean Po() {
        return this.dtp;
    }

    public boolean Qo() {
        return this.dtq;
    }

    public boolean Qp() {
        return this.dtr;
    }

    public boolean Qq() {
        return this.dts;
    }

    public boolean Ph() {
        return this.dtt;
    }

    public boolean Qg() {
        return this.dtu;
    }

    public boolean Qr() {
        return this.dtv;
    }

    public int Qs() {
        return this.dtw;
    }

    public int Qt() {
        return this.dtx;
    }

    public int Qu() {
        return this.dty;
    }

    public int Qv() {
        return this.dtz;
    }

    public int Qw() {
        return this.dtA;
    }

    public boolean PD() {
        return this.dtB;
    }

    public boolean Qd() {
        return this.dtC;
    }

    public boolean PC() {
        return this.dtD;
    }

    public boolean Qx() {
        return this.dtE;
    }

    private static int bX(int n2) {
        return Math.max(0, Math.min(100, n2));
    }
}

