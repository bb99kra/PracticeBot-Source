/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.A;
import com.sheldera.practicebot.x.D;
import com.sheldera.practicebot.x.ab;
import com.sheldera.practicebot.x.ac;
import com.sheldera.practicebot.x.af;
import com.sheldera.practicebot.x.au;
import com.sheldera.practicebot.x.av;
import com.sheldera.practicebot.x.ax;
import com.sheldera.practicebot.x.ay;
import com.sheldera.practicebot.x.az;
import com.sheldera.practicebot.x.f0;
import com.sheldera.practicebot.x.f1;
import com.sheldera.practicebot.x.k;
import com.sheldera.practicebot.x.o;
import com.sheldera.practicebot.x.y;
import com.sheldera.practicebot.x.z1;
import java.util.List;
import java.util.function.BiFunction;
import java.util.function.Function;

public class as<T> {
    private final ac<T> m1;
    private final f0 n0;

    protected as(int n2, f0 f02) {
        this.m1 = ac.d(n2 + 1);
        this.n0 = f02;
    }

    protected as(ac<T> ac2) {
        this.m1 = ac2;
        this.n0 = new f1();
    }

    public static <T> as<T> l(int n2) {
        return new as<T>(n2, new f1());
    }

    public static <T> as<T> b(int n2, f0 f02) {
        return new as<T>(n2, f02);
    }

    public static <T> as<T> b(ac<T> ac2) {
        return new as<T>(ac2);
    }

    public int size() {
        return this.m1.size();
    }

    public T a(double[] dArray, long l2, T t2) {
        return this.m1.a(this.d(dArray, l2), t2);
    }

    public boolean a(double[] dArray, long l2) {
        return this.m1.c(this.d(dArray, l2));
    }

    public T b(double[] dArray, long l2) {
        return this.m1.d(this.d(dArray, l2));
    }

    public T c(double[] dArray, long l2) {
        return this.m1.e(this.d(dArray, l2));
    }

    public av<T> f1() {
        return new av<T>(this.m1.bm(), this.m1.bn() - 1, this.n0);
    }

    public ay<T> e(double[] dArray, double[] dArray2) {
        long[] lArray = new long[dArray.length + 1];
        long[] lArray2 = new long[dArray2.length + 1];
        this.n0.a(dArray, lArray);
        this.n0.a(dArray2, lArray2);
        lArray[lArray.length - 1] = Long.MIN_VALUE;
        lArray2[lArray2.length - 1] = Long.MAX_VALUE;
        return new ay(this.m1.c(lArray, lArray2), this.m1.bn() - 1, this.n0);
    }

    public az<T> c(double d2, double ... dArray) {
        return this.b(d2, o.af, dArray);
    }

    public az<T> b(double d2, k k2, double ... dArray) {
        if (k2 == null) {
            k2 = o.af;
        }
        long[] lArray = new long[dArray.length + 1];
        this.n0.a(dArray, lArray);
        ab<T> ab2 = this.m1.a(d2, k2, lArray);
        return new az<T>(ab2, this.m1, this.n0);
    }

    public int bn() {
        return this.m1.bn();
    }

    public ax<T> b(int n2, double ... dArray) {
        long[] lArray = new long[dArray.length + 1];
        this.n0.a(dArray, lArray);
        af<T> af2 = this.m1.a(n2, (k)o.af, null, lArray);
        return new ax<T>(af2, this.m1.bn() - 1, this.n0);
    }

    public ax<T> c(int n2, k k2, double ... dArray) {
        long[] lArray = new long[dArray.length + 1];
        this.n0.a(dArray, lArray);
        af<T> af2 = this.m1.a(n2, k2, null, lArray);
        return new ax<T>(af2, this.m1.bn() - 1, this.n0);
    }

    public T a(double[] dArray, long l2, double[] dArray2) {
        return (T)this.m1.d(this.d(dArray, l2), this.d(dArray2, l2));
    }

    public List<au<T>> c(double[] dArray, double[] dArray2) {
        return this.a(dArray, dArray2, Integer.MAX_VALUE, null, t2 -> new au(A.p(t2.ae()), t2.ae()[dArray.length], t2.ag()));
    }

    public <R> List<R> a(double[] dArray, double[] dArray2, int n2, y y2, z1<T, R> z12) {
        long[] lArray = new long[dArray.length];
        long[] lArray2 = new long[dArray2.length];
        this.n0.a(dArray, lArray2);
        this.n0.a(dArray2, lArray);
        return this.m1.a(lArray2, lArray, n2, y2, z12);
    }

    public void clear() {
        this.m1.clear();
    }

    public ac<T> bw() {
        return this.m1;
    }

    public f0 bx() {
        return this.n0;
    }

    public String u() {
        return this.m1.u();
    }

    public String toString() {
        return this.m1.toString();
    }

    public D bk() {
        return this.m1.bk();
    }

    public T b(double[] dArray, long l2, T t2) {
        T t3 = this.b(dArray, l2);
        return t3 == null ? t2 : t3;
    }

    public T c(double[] dArray, long l2, T t2) {
        return this.m1.d(this.d(dArray, l2), t2);
    }

    public boolean d(double[] dArray, long l2, T t2) {
        return this.m1.e(this.d(dArray, l2), t2);
    }

    public boolean a(double[] dArray, long l2, T t2, T t3) {
        return this.m1.a(this.d(dArray, l2), t2, t3);
    }

    public T e(double[] dArray, long l2, T t2) {
        return this.m1.f(this.d(dArray, l2), t2);
    }

    public T a(double[] dArray, long l2, Function<double[], ? extends T> function) {
        return (T)this.m1.a(this.d(dArray, l2), lArray -> function.apply(dArray));
    }

    public T a(double[] dArray, long l2, BiFunction<double[], ? super T, ? extends T> biFunction) {
        return (T)this.m1.a(this.d(dArray, l2), (lArray, object) -> biFunction.apply(dArray, (Object)object));
    }

    public T b(double[] dArray, long l2, BiFunction<double[], ? super T, ? extends T> biFunction) {
        return (T)this.m1.b(this.d(dArray, l2), (lArray, object) -> biFunction.apply(dArray, (Object)object));
    }

    private long[] d(double[] dArray, long l2) {
        long[] lArray = new long[dArray.length + 1];
        this.n0.a(dArray, lArray);
        lArray[dArray.length] = l2;
        return lArray;
    }
}

