/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

public class wL<V> {
    V dLr;
    V dLs;
    wL<V> dMs;
    wL<V> dMt;
    long dMu;
    long dMv;
    byte dMw;

    wL(long l2, V v2, long l3, V v3, int n2) {
        this.dMu = l2;
        this.dLr = v2;
        this.dMv = l3;
        this.dLs = v3;
        this.dMw = (byte)n2;
    }

    wL(wL<V> wL2) {
        this.dLr = wL2.dLr;
        this.dLs = wL2.dLs;
        this.dMs = wL2.dMs;
        this.dMt = wL2.dMt;
        this.dMu = wL2.dMu;
        this.dMv = wL2.dMv;
        this.dMw = wL2.dMw;
    }
}

