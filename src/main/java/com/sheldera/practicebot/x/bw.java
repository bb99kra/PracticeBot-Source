/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.A;
import com.sheldera.practicebot.x.B;
import com.sheldera.practicebot.x.bt;
import com.sheldera.practicebot.x.by;
import com.sheldera.practicebot.x.bz;
import com.sheldera.practicebot.x.c0;
import com.sheldera.practicebot.x.c1;
import com.sheldera.practicebot.x.h1;
import com.sheldera.practicebot.x.i0;
import com.sheldera.practicebot.x.y;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

public class bw
implements Iterable<by> {
    private final int bF;
    private final bt bG;
    private final h1 bH;
    private final double[] bI;
    private final double[] bJ;

    public bw(int n2) {
        this(bt.p(n2 * 2));
    }

    public bw(bt bt2) {
        this(bt2, new i0(bt2.z1()));
    }

    public bw(bt bt2, h1 h12) {
        this.bF = bt2.z1() / 2;
        if (this.bF * 2 != bt2.z1()) {
            throw new IllegalArgumentException("The backing tree's DIM must be a multiple of 2");
        }
        this.bG = bt2;
        this.bH = h12;
        this.bI = new double[this.bF];
        Arrays.fill(this.bI, Double.NEGATIVE_INFINITY);
        this.bJ = new double[this.bF];
        Arrays.fill(this.bJ, Double.POSITIVE_INFINITY);
    }

    public boolean n(double[] dArray, double[] dArray2) {
        long[] lArray = new long[dArray.length * 2];
        this.bH.a(dArray, dArray2, lArray);
        return this.bG.b(lArray);
    }

    public boolean o(double[] dArray, double[] dArray2) {
        long[] lArray = new long[dArray.length * 2];
        this.bH.a(dArray, dArray2, lArray);
        return this.bG.f(lArray);
    }

    public boolean h(double[] dArray, double[] dArray2) {
        long[] lArray = new long[dArray.length * 2];
        this.bH.a(dArray, dArray2, lArray);
        return this.bG.c(lArray);
    }

    public boolean a(by by2) {
        return this.n(by2.u1(), by2.v0());
    }

    public boolean b(by by2) {
        return this.o(by2.u1(), by2.v0());
    }

    public boolean c(by by2) {
        return this.h(by2.u1(), by2.v0());
    }

    public bz d(by by2) {
        return this.p(by2.u1(), by2.v0());
    }

    public bz e(by by2) {
        return this.q(by2.u1(), by2.v0());
    }

    public bz p(double[] dArray, double[] dArray2) {
        long[] lArray = new long[dArray.length << 1];
        long[] lArray2 = new long[dArray.length << 1];
        this.bH.a(dArray, dArray, lArray2);
        this.bH.a(dArray2, dArray2, lArray);
        return new bz(this, this.bG.m(lArray2, lArray), this.bF, null);
    }

    public bz q(double[] dArray, double[] dArray2) {
        long[] lArray = new long[dArray.length << 1];
        long[] lArray2 = new long[dArray.length << 1];
        this.bH.a(this.bI, dArray, lArray2);
        this.bH.a(dArray2, this.bJ, lArray);
        return new bz(this, this.bG.m(lArray2, lArray), this.bF, null);
    }

    @Override
    public Iterator<by> iterator() {
        return new c0(this, this.bG.z0(), this.bF, null);
    }

    public bt C() {
        return this.bG;
    }

    public boolean b(double[] dArray, double[] dArray2, double[] dArray3, double[] dArray4) {
        long[] lArray = new long[dArray.length << 1];
        long[] lArray2 = new long[dArray.length << 1];
        this.bH.a(dArray, dArray2, lArray);
        this.bH.a(dArray3, dArray4, lArray2);
        return this.bG.n(lArray, lArray2);
    }

    public List<by> k(double[] dArray, double[] dArray2) {
        return this.a(dArray, dArray2, Integer.MAX_VALUE, null, lArray -> new by(A.p(lArray)));
    }

    public <R> List<R> a(double[] dArray, double[] dArray2, int n2, y y2, B<R> b2) {
        long[] lArray = new long[dArray.length << 1];
        long[] lArray2 = new long[dArray.length << 1];
        this.bH.a(this.bI, dArray, lArray2);
        this.bH.a(dArray2, this.bJ, lArray);
        return ((c1)this.bG).a(lArray2, lArray, n2, y2, b2);
    }

    public int size() {
        return this.bG.size();
    }

    static /* synthetic */ h1 a(bw bw2) {
        return bw2.bH;
    }
}

