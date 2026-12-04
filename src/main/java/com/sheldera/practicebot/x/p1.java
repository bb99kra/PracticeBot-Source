/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

class p1 {
    final int dg;
    final long dh;
    final long di;
    final long dj;
    final long dk;
    long dl;

    public p1(int n2, long l2, long l3, long l4, long l5) {
        this.dg = n2;
        this.dh = l2;
        this.di = l3;
        this.dj = l4;
        this.dk = l5;
    }

    public void j(long l2) {
        this.dl += l2;
    }

    public String toString() {
        return "threads=" + this.dg + "  id=" + this.di + "  dur=" + this.dh + "  diff=" + this.dl;
    }
}

