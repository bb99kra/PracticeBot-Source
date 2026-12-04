/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.i;

public class ah {
    public static final int bi = 0;
    public static final int bj = 1;
    public static final int bk = 2;
    public static final int bl = 3;
    private int bm;
    private int bn;
    private boolean[] bo;
    private int bp = 0;
    private i bq = i.aa;

    public ah(int n2) {
        this.bm = n2;
        this.bn = n2;
        this.bo = new boolean[this.bm];
    }

    public void e(int n2) {
        this.bo[n2] = true;
        ++this.bn;
    }

    public int bq() {
        return this.bn;
    }

    public int bn() {
        return this.bm;
    }

    public int br() {
        return 64;
    }

    public int[] bs() {
        int[] nArray = new int[this.bn - this.bm];
        int n2 = 0;
        for (int i2 = 0; i2 < this.bo.length; ++i2) {
            if (!this.bo[i2]) continue;
            nArray[n2] = i2;
            ++n2;
        }
        return nArray;
    }

    public void f(int n2) {
        this.bp = n2;
    }

    public int bt() {
        return this.bp;
    }

    public void a(i i2) {
        this.bq = i2;
    }

    public i bu() {
        return this.bq;
    }
}

