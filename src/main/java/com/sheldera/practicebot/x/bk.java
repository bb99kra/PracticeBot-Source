/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.ag;
import com.sheldera.practicebot.x.bh;
import com.sheldera.practicebot.x.bj;
import com.sheldera.practicebot.x.g1;
import java.util.Arrays;

public class bk<T>
extends bj<T> {
    private final long[] aA;
    private final long[] aB;
    private final ag<T> aC;
    private final long[] aD;
    private final long[] aE;
    private final boolean aF;

    private bk(ag<T> ag2, int n2, g1 g12, boolean bl2) {
        super(ag2, n2, g12, null);
        this.aC = ag2;
        this.aD = new long[n2];
        Arrays.fill(this.aD, Long.MIN_VALUE);
        this.aE = new long[n2];
        Arrays.fill(this.aE, Long.MAX_VALUE);
        this.aF = bl2;
        this.aA = new long[n2 * 2];
        this.aB = new long[n2 * 2];
    }

    public void l(long[] lArray, long[] lArray2) {
        if (this.aF) {
            this.Y.b(this.aD, lArray, this.aA);
            this.Y.b(lArray2, this.aE, this.aB);
        } else {
            this.Y.b(lArray, lArray, this.aA);
            this.Y.b(lArray2, lArray2, this.aB);
        }
        this.aC.f(this.aA, this.aB);
    }

    /* synthetic */ bk(ag ag2, int n2, g1 g12, boolean bl2, bh bh2) {
        this(ag2, n2, g12, bl2);
    }
}

