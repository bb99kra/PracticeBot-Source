/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.D;
import com.sheldera.practicebot.x.ac;
import com.sheldera.practicebot.x.ag;
import com.sheldera.practicebot.x.bi;
import com.sheldera.practicebot.x.bj;
import com.sheldera.practicebot.x.bk;
import com.sheldera.practicebot.x.bl;
import com.sheldera.practicebot.x.g1;
import com.sheldera.practicebot.x.h0;
import java.util.Arrays;
import java.util.Iterator;
import java.util.function.BiFunction;

public class bg<T>
implements Iterable<T> {
    private final int O;
    private final ac<T> P;
    private final g1 Q;
    private final long[] R;
    private final long[] S;

    private bg(int n2) {
        this(ac.d(n2 * 2));
    }

    public bg(ac<T> ac2) {
        this.O = ac2.bn() / 2;
        if (this.O * 2 != ac2.bn()) {
            throw new IllegalArgumentException("The backing tree's DIM must be a multiple of 2");
        }
        this.P = ac2;
        this.Q = new h0();
        this.R = new long[this.O];
        Arrays.fill(this.R, Long.MIN_VALUE);
        this.S = new long[this.O];
        Arrays.fill(this.S, Long.MAX_VALUE);
    }

    public static <T> bg<T> c(ac<T> ac2) {
        return new bg<T>(ac2);
    }

    public static <T> bg<T> n(int n2) {
        return new bg<T>(n2);
    }

    public T b(long[] lArray, long[] lArray2, T t2) {
        long[] lArray3 = new long[lArray.length * 2];
        this.Q.b(lArray, lArray2, lArray3);
        return this.P.a(lArray3, t2);
    }

    public T g(long[] lArray, long[] lArray2) {
        long[] lArray3 = new long[lArray.length * 2];
        this.Q.b(lArray, lArray2, lArray3);
        return this.P.e(lArray3);
    }

    public boolean h(long[] lArray, long[] lArray2) {
        long[] lArray3 = new long[lArray.length * 2];
        this.Q.b(lArray, lArray2, lArray3);
        return this.P.c(lArray3);
    }

    public T i(long[] lArray, long[] lArray2) {
        long[] lArray3 = new long[lArray.length * 2];
        this.Q.b(lArray, lArray2, lArray3);
        return this.P.d(lArray3);
    }

    public T a(bi<T> bi2) {
        return this.b(bi2.r0(), bi2.r1(), bi2.value());
    }

    public T b(bi<T> bi2) {
        return this.g(bi2.r0(), bi2.r1());
    }

    public boolean c(bi<T> bi2) {
        return this.h(bi2.r0(), bi2.r1());
    }

    public bk<T> d(bi<T> bi2) {
        return this.j(bi2.r0(), bi2.r1());
    }

    public bk<T> e(bi<T> bi2) {
        return this.k(bi2.r0(), bi2.r1());
    }

    public bk<T> j(long[] lArray, long[] lArray2) {
        long[] lArray3 = new long[lArray.length << 1];
        long[] lArray4 = new long[lArray.length << 1];
        this.Q.b(lArray, lArray, lArray4);
        this.Q.b(lArray2, lArray2, lArray3);
        return new bk((ag)this.P.c(lArray4, lArray3), this.O, this.Q, false, null);
    }

    public bk<T> k(long[] lArray, long[] lArray2) {
        long[] lArray3 = new long[lArray.length << 1];
        long[] lArray4 = new long[lArray.length << 1];
        this.Q.b(this.R, lArray, lArray4);
        this.Q.b(lArray2, this.S, lArray3);
        return new bk((ag)this.P.c(lArray4, lArray3), this.O, this.Q, true, null);
    }

    public bj<T> q1() {
        return new bj(this.P.bm(), this.O, this.Q, null);
    }

    public T a(long[] lArray, long[] lArray2, long[] lArray3, long[] lArray4) {
        long[] lArray5 = new long[lArray.length << 1];
        long[] lArray6 = new long[lArray.length << 1];
        this.Q.b(lArray, lArray2, lArray5);
        this.Q.b(lArray3, lArray4, lArray6);
        return (T)this.P.d(lArray5, lArray6);
    }

    public int size() {
        return this.P.size();
    }

    public void clear() {
        this.P.clear();
    }

    public int bn() {
        return this.O;
    }

    public D bk() {
        return this.P.bk();
    }

    public String u() {
        return this.P.u();
    }

    public T c(long[] lArray, long[] lArray2, T t2) {
        T t3 = this.i(lArray, lArray2);
        return t3 == null ? t2 : t3;
    }

    public T d(long[] lArray, long[] lArray2, T t2) {
        long[] lArray3 = new long[lArray.length * 2];
        this.Q.b(lArray, lArray2, lArray3);
        return this.P.d(lArray3, t2);
    }

    public boolean e(long[] lArray, long[] lArray2, T t2) {
        long[] lArray3 = new long[lArray.length * 2];
        this.Q.b(lArray, lArray2, lArray3);
        return this.P.e(lArray3, t2);
    }

    public boolean a(long[] lArray, long[] lArray2, T t2, T t3) {
        long[] lArray3 = new long[lArray.length * 2];
        this.Q.b(lArray, lArray2, lArray3);
        return this.P.a(lArray3, t2, t3);
    }

    public T f(long[] lArray, long[] lArray2, T t2) {
        long[] lArray3 = new long[lArray.length * 2];
        this.Q.b(lArray, lArray2, lArray3);
        return this.P.f(lArray3, t2);
    }

    public T a(long[] lArray, long[] lArray2, BiFunction<long[], long[], ? extends T> biFunction) {
        long[] lArray4 = new long[lArray.length * 2];
        this.Q.b(lArray, lArray2, lArray4);
        return (T)this.P.a(lArray4, lArray3 -> biFunction.apply(lArray, lArray2));
    }

    public T a(long[] lArray, long[] lArray2, bl<long[], ? super T, ? extends T> bl2) {
        long[] lArray4 = new long[lArray.length * 2];
        this.Q.b(lArray, lArray2, lArray4);
        return (T)this.P.a(lArray4, (lArray3, object) -> bl2.a(lArray, lArray2, (Object)object));
    }

    public T b(long[] lArray, long[] lArray2, bl<long[], ? super T, ? extends T> bl2) {
        long[] lArray4 = new long[lArray.length * 2];
        this.Q.b(lArray, lArray2, lArray4);
        return (T)this.P.b(lArray4, (lArray3, object) -> bl2.a(lArray, lArray2, (Object)object));
    }

    @Override
    public /* synthetic */ Iterator iterator() {
        return this.q1();
    }
}

