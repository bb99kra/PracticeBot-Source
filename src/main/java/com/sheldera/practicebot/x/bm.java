/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.ac;
import com.sheldera.practicebot.x.bo;
import com.sheldera.practicebot.x.bp;
import com.sheldera.practicebot.x.bq;
import com.sheldera.practicebot.x.br;
import com.sheldera.practicebot.x.bs;
import com.sheldera.practicebot.x.h1;
import com.sheldera.practicebot.x.i0;
import com.sheldera.practicebot.x.k;
import com.sheldera.practicebot.x.q;
import com.sheldera.practicebot.x.s;
import com.sheldera.practicebot.x.y;
import com.sheldera.practicebot.x.z1;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.function.BiFunction;

public class bm<T>
implements Iterable<T> {
    private final int aG;
    private final ac<T> aH;
    private final h1 aI;
    private final q aJ;
    private final double[] aK;
    private final double[] aL;

    protected bm(int n2) {
        this(ac.d(n2 * 2));
    }

    public bm(ac<T> ac2) {
        this(ac2, new i0(ac2.bn()));
    }

    public bm(ac<T> ac2, h1 h12) {
        this.aG = ac2.bn() / 2;
        if (this.aG * 2 != ac2.bn()) {
            throw new IllegalArgumentException("The backing tree's DIM must be a multiple of 2");
        }
        this.aH = ac2;
        this.aI = h12;
        this.aJ = new s(h12, this.aG);
        this.aK = new double[this.aG];
        Arrays.fill(this.aK, Double.NEGATIVE_INFINITY);
        this.aL = new double[this.aG];
        Arrays.fill(this.aL, Double.POSITIVE_INFINITY);
    }

    public static <T> bm<T> d(ac<T> ac2) {
        return new bm<T>(ac2, new i0(ac2.bn()));
    }

    public static <T> bm<T> o(int n2) {
        return new bm<T>(n2);
    }

    public static <T> bm<T> a(int n2, h1 h12) {
        return new bm(ac.d(n2 * 2), h12);
    }

    public T a(double[] dArray, double[] dArray2, T t2) {
        long[] lArray = new long[dArray.length * 2];
        this.aI.a(dArray, dArray2, lArray);
        return this.aH.a(lArray, t2);
    }

    public T g(double[] dArray, double[] dArray2) {
        long[] lArray = new long[dArray.length * 2];
        this.aI.a(dArray, dArray2, lArray);
        return this.aH.e(lArray);
    }

    public boolean h(double[] dArray, double[] dArray2) {
        long[] lArray = new long[dArray.length * 2];
        this.aI.a(dArray, dArray2, lArray);
        return this.aH.c(lArray);
    }

    public T a(bo<T> bo2) {
        return this.a(bo2.u1(), bo2.v0(), bo2.value());
    }

    public T b(bo<T> bo2) {
        return this.g(bo2.u1(), bo2.v0());
    }

    public boolean c(bo<T> bo2) {
        return this.h(bo2.u1(), bo2.v0());
    }

    public br<T> d(bo<T> bo2) {
        return this.i(bo2.u1(), bo2.v0());
    }

    public br<T> e(bo<T> bo2) {
        return this.j(bo2.u1(), bo2.v0());
    }

    public br<T> i(double[] dArray, double[] dArray2) {
        long[] lArray = new long[dArray.length << 1];
        long[] lArray2 = new long[dArray.length << 1];
        this.aI.a(dArray, dArray, lArray2);
        this.aI.a(dArray2, dArray2, lArray);
        return new br(this.aH.c(lArray2, lArray), this.aG, this.aI, false);
    }

    public br<T> j(double[] dArray, double[] dArray2) {
        long[] lArray = new long[dArray.length << 1];
        long[] lArray2 = new long[dArray.length << 1];
        this.aI.a(this.aK, dArray, lArray2);
        this.aI.a(dArray2, this.aL, lArray);
        return new br(this.aH.c(lArray2, lArray), this.aG, this.aI, true);
    }

    public bq<T> a(int n2, q q2, double ... dArray) {
        long[] lArray = new long[2 * this.aG];
        this.aI.a(dArray, dArray, lArray);
        q q3 = q2 == null ? this.aJ : q2;
        return new bq<T>(this.aH.a(n2, (k)q3, null, lArray), this.aG, this.aI);
    }

    public bp<T> t0() {
        return new bp(this.aH.bm(), this.aG, this.aI);
    }

    public T a(double[] dArray, double[] dArray2, double[] dArray3, double[] dArray4) {
        long[] lArray = new long[dArray.length << 1];
        long[] lArray2 = new long[dArray.length << 1];
        this.aI.a(dArray, dArray2, lArray);
        this.aI.a(dArray3, dArray4, lArray2);
        return (T)this.aH.d(lArray, lArray2);
    }

    public List<bo<T>> k(double[] dArray, double[] dArray2) {
        return this.b(dArray, dArray2, Integer.MAX_VALUE, null, t2 -> {
            double[] dArray2 = new double[dArray.length];
            double[] dArray3 = new double[dArray.length];
            this.aI.a(t2.ae(), dArray2, dArray3);
            return new bo(dArray2, dArray3, t2.ag());
        });
    }

    public <R> List<R> b(double[] dArray, double[] dArray2, int n2, y y2, z1<T, R> z12) {
        long[] lArray = new long[dArray.length << 1];
        long[] lArray2 = new long[dArray.length << 1];
        this.aI.a(this.aK, dArray, lArray2);
        this.aI.a(dArray2, this.aL, lArray);
        return this.aH.a(lArray2, lArray, n2, y2, z12);
    }

    public int size() {
        return this.aH.size();
    }

    public T l(double[] dArray, double[] dArray2) {
        long[] lArray = new long[dArray.length * 2];
        this.aI.a(dArray, dArray2, lArray);
        return this.aH.d(lArray);
    }

    public void clear() {
        this.aH.clear();
    }

    public ac<T> bw() {
        return this.aH;
    }

    public h1 t1() {
        return this.aI;
    }

    public String toString() {
        return this.aH.toString();
    }

    public int u0() {
        return this.aG;
    }

    public T b(double[] dArray, double[] dArray2, T t2) {
        T t3 = this.l(dArray, dArray2);
        return t3 == null ? t2 : t3;
    }

    public T c(double[] dArray, double[] dArray2, T t2) {
        long[] lArray = new long[dArray.length * 2];
        this.aI.a(dArray, dArray2, lArray);
        return this.aH.d(lArray, t2);
    }

    public boolean d(double[] dArray, double[] dArray2, T t2) {
        long[] lArray = new long[dArray.length * 2];
        this.aI.a(dArray, dArray2, lArray);
        return this.aH.e(lArray, t2);
    }

    public boolean a(double[] dArray, double[] dArray2, T t2, T t3) {
        long[] lArray = new long[dArray.length * 2];
        this.aI.a(dArray, dArray2, lArray);
        return this.aH.a(lArray, t2, t3);
    }

    public T e(double[] dArray, double[] dArray2, T t2) {
        long[] lArray = new long[dArray.length * 2];
        this.aI.a(dArray, dArray2, lArray);
        return this.aH.f(lArray, t2);
    }

    public T a(double[] dArray, double[] dArray2, BiFunction<double[], double[], ? extends T> biFunction) {
        long[] lArray2 = new long[dArray.length * 2];
        this.aI.a(dArray, dArray2, lArray2);
        return (T)this.aH.a(lArray2, lArray -> biFunction.apply(dArray, dArray2));
    }

    public T a(double[] dArray, double[] dArray2, bs<double[], ? super T, ? extends T> bs2) {
        long[] lArray2 = new long[dArray.length * 2];
        this.aI.a(dArray, dArray2, lArray2);
        return (T)this.aH.a(lArray2, (lArray, object) -> bs2.a(dArray, dArray2, (Object)object));
    }

    public T b(double[] dArray, double[] dArray2, bs<double[], ? super T, ? extends T> bs2) {
        long[] lArray2 = new long[dArray.length * 2];
        this.aI.a(dArray, dArray2, lArray2);
        return (T)this.aH.b(lArray2, (long[] lArray, ? super T object) -> bs2.a(dArray, dArray2, (Object)object));
    }

    @Override
    public /* synthetic */ Iterator iterator() {
        return this.t0();
    }
}

