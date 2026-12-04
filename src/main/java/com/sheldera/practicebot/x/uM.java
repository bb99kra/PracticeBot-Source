/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

public final class uM {
    private final boolean dsa;
    private final String dsb;
    private final double dsc;
    private final boolean dsd;
    private final boolean dse;
    private final boolean dsf;
    private final boolean dsg;
    private final boolean dsh;
    private final boolean dsi;
    private final boolean dsj;
    private final double dsk;
    private final double dsl;
    private final long dsm;
    private final double dsn;
    private final long dso;
    private final long dsp;
    private final long dsq;
    private final long dsr;
    private final long dss;
    private final int dst;
    private final long dsu;
    private final long dsv;
    private final int dsw;
    private final long dsx;
    private final long dsy;
    private final int dsz;

    public uM(boolean bl2, String string, double d2, boolean bl3, boolean bl4, boolean bl5, boolean bl6, boolean bl7, boolean bl8, boolean bl9, double d3, double d4, long l2) {
        this(bl2, string, d2, bl3, bl4, bl5, bl6, bl7, bl8, bl9, d3, d4, l2, 100.0, 220L, 320L, 130L, 190L, 800L, 35, 180L, 380L, 18, 160L, 360L, 45);
    }

    public uM(boolean bl2, String string, double d2, boolean bl3, boolean bl4, boolean bl5, boolean bl6, boolean bl7, boolean bl8, boolean bl9, double d3, double d4, long l2, long l3, long l4, long l5, long l6, long l7, int n2, long l8, long l9, int n3, long l10, long l11, int n4) {
        this(bl2, string, d2, bl3, bl4, bl5, bl6, bl7, bl8, bl9, d3, d4, l2, 100.0, l3, l4, l5, l6, l7, n2, l8, l9, n3, l10, l11, n4);
    }

    public uM(boolean bl2, String string, double d2, boolean bl3, boolean bl4, boolean bl5, boolean bl6, boolean bl7, boolean bl8, boolean bl9, double d3, double d4, long l2, double d5, long l3, long l4, long l5, long l6, long l7, int n2, long l8, long l9, int n3, long l10, long l11, int n4) {
        this.dsa = bl2;
        this.dsb = string;
        this.dsc = d2;
        this.dsd = bl3;
        this.dse = bl4;
        this.dsf = bl5;
        this.dsg = bl6;
        this.dsh = bl7;
        this.dsi = bl8;
        this.dsj = bl9;
        this.dsk = d3;
        this.dsl = d4;
        this.dsm = l2;
        this.dsn = Math.max(1.0, Math.min(360.0, d5));
        this.dso = uM.ac(l3, l4);
        this.dsp = uM.ad(l3, l4);
        this.dsq = uM.ac(l5, l6);
        this.dsr = uM.ad(l5, l6);
        this.dss = Math.max(100L, l7);
        this.dst = uM.cK(n2);
        this.dsu = uM.aa(l8, l9);
        this.dsv = uM.ab(l8, l9);
        this.dsw = uM.cK(n3);
        this.dsx = uM.aa(l10, l11);
        this.dsy = uM.ab(l10, l11);
        this.dsz = uM.cK(n4);
    }

    public uM(uM uM2) {
        this(uM2.dsa, uM2.dsb, uM2.dsc, uM2.dsd, uM2.dse, uM2.dsf, uM2.dsg, uM2.dsh, uM2.dsi, uM2.dsj, uM2.dsk, uM2.dsl, uM2.dsm, uM2.dsn, uM2.dso, uM2.dsp, uM2.dsq, uM2.dsr, uM2.dss, uM2.dst, uM2.dsu, uM2.dsv, uM2.dsw, uM2.dsx, uM2.dsy, uM2.dsz);
    }

    private static long ac(long l2, long l3) {
        long l4 = Math.max(1L, l2);
        long l5 = Math.max(1L, l3);
        return Math.min(l4, l5);
    }

    private static long ad(long l2, long l3) {
        long l4 = Math.max(1L, l2);
        long l5 = Math.max(1L, l3);
        return Math.max(l4, l5);
    }

    private static long aa(long l2, long l3) {
        long l4 = Math.max(0L, l2);
        long l5 = Math.max(0L, l3);
        return Math.min(l4, l5);
    }

    private static long ab(long l2, long l3) {
        long l4 = Math.max(0L, l2);
        long l5 = Math.max(0L, l3);
        return Math.max(l4, l5);
    }

    private static int cK(int n2) {
        return Math.max(0, Math.min(100, n2));
    }

    public boolean isEnabled() {
        return this.dsa;
    }

    public String PR() {
        return this.dsb;
    }

    public double Hv() {
        return this.dsc;
    }

    public boolean Hx() {
        return this.dsd;
    }

    public boolean Hy() {
        return this.dse;
    }

    public boolean Hz() {
        return this.dsf;
    }

    public boolean HA() {
        return this.dsg;
    }

    public boolean HB() {
        return this.dsh;
    }

    public boolean HC() {
        return this.dsi;
    }

    public boolean HD() {
        return this.dsj;
    }

    public double HE() {
        return this.dsk;
    }

    public double HF() {
        return this.dsl;
    }

    public long HG() {
        return this.dsm;
    }

    public double HH() {
        return this.dsn;
    }

    public long HJ() {
        return this.dso;
    }

    public long HK() {
        return this.dsp;
    }

    public long HM() {
        return this.dsq;
    }

    public long HN() {
        return this.dsr;
    }

    public long HW() {
        return this.dss;
    }

    public int HO() {
        return this.dst;
    }

    public long HP() {
        return this.dsu;
    }

    public long HQ() {
        return this.dsv;
    }

    public int HR() {
        return this.dsw;
    }

    public long HS() {
        return this.dsx;
    }

    public long HT() {
        return this.dsy;
    }

    public int HU() {
        return this.dsz;
    }
}

