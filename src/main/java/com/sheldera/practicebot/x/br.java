/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.ag;
import com.sheldera.practicebot.x.bp;
import com.sheldera.practicebot.x.h1;
import java.util.Arrays;

public class br<T>
extends bp<T> {
    private final long[] aZ;
    private final long[] bA;
    private final ag<T> bB;
    private final double[] bC;
    private final double[] bD;
    private final boolean bE;

    protected br(ag<T> ag2, int n2, h1 h12, boolean bl2) {
        super(ag2, n2, h12);
        this.bB = ag2;
        this.bC = new double[n2];
        Arrays.fill(this.bC, Double.NEGATIVE_INFINITY);
        this.bD = new double[n2];
        Arrays.fill(this.bD, Double.POSITIVE_INFINITY);
        this.bE = bl2;
        this.aZ = new long[n2 * 2];
        this.bA = new long[n2 * 2];
    }

    public br<T> m(double[] dArray, double[] dArray2) {
        if (this.bE) {
            this.aQ.a(this.bC, dArray, this.aZ);
            this.aQ.a(dArray2, this.bD, this.bA);
        } else {
            this.aQ.a(dArray, dArray, this.aZ);
            this.aQ.a(dArray2, dArray2, this.bA);
        }
        this.bB.f(this.aZ, this.bA);
        return this;
    }
}

