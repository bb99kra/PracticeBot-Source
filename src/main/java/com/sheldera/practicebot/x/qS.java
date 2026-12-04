/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

public class qS {
    public final double cLF;
    public final double cLG;
    public final long cLH;
    public final long cLI;
    public final long cLJ;
    public final long cLK;
    public final long cLL;
    public final long cLM;
    public final long cLN;
    public final int cLO;
    public final long cLP;
    public final long cLQ;
    public final int cLR;
    public final long cLS;
    public final long cLT;
    public final int cLU;

    public qS(double d2, double d3, long l2, long l3, long l4) {
        this(d2, d3, l2, l2, l3, l3, l4);
    }

    public qS(double d2, double d3, long l2, long l3, long l4, long l5, long l6) {
        this(d2, d3, l2, l3, l4, l5, l6, 0, 0L, 0L, 0, 0L, 0L, 0);
    }

    public qS(double d2, double d3, long l2, long l3, long l4, long l5, long l6, int n2, long l7, long l8, int n3, long l9, long l10, int n4) {
        this.cLF = d2;
        this.cLG = d3;
        this.cLJ = qS.ac(l2, l3);
        this.cLK = qS.ad(l2, l3);
        this.cLL = qS.ac(l4, l5);
        this.cLM = qS.ad(l4, l5);
        this.cLH = this.cLK;
        this.cLI = this.cLM;
        this.cLN = Math.max(100L, l6);
        this.cLO = qS.cK(n2);
        this.cLP = qS.aa(l7, l8);
        this.cLQ = qS.ab(l7, l8);
        this.cLR = qS.cK(n3);
        this.cLS = qS.aa(l9, l10);
        this.cLT = qS.ab(l9, l10);
        this.cLU = qS.cK(n4);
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

    public String toString() {
        return "DifficultyPreset{aggression=" + this.cLF + ", place=" + this.cLJ + "-" + this.cLK + ", break=" + this.cLL + "-" + this.cLM + ", sword=" + this.cLN + ", reaction=" + this.cLO + "%/" + this.cLP + "-" + this.cLQ + ", miss=" + this.cLR + "%/" + this.cLS + "-" + this.cLT + ", pearl-restraint=" + this.cLU + "%}";
    }
}

