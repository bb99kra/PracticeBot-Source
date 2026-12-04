/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.A;
import com.sheldera.practicebot.x.D;
import com.sheldera.practicebot.x.ab;
import com.sheldera.practicebot.x.ac;
import com.sheldera.practicebot.x.af;
import com.sheldera.practicebot.x.ak;
import com.sheldera.practicebot.x.al;
import com.sheldera.practicebot.x.an;
import com.sheldera.practicebot.x.ao;
import com.sheldera.practicebot.x.ap;
import com.sheldera.practicebot.x.f0;
import com.sheldera.practicebot.x.f1;
import com.sheldera.practicebot.x.k;
import com.sheldera.practicebot.x.l;
import com.sheldera.practicebot.x.y;
import com.sheldera.practicebot.x.z1;
import java.util.List;
import java.util.function.BiFunction;
import java.util.function.Function;

public class ai<T> {
    private final ac<T> br;
    private final f0 bs;

    protected ai(int n2, f0 f02) {
        this.br = ac.d(n2);
        this.bs = f02;
    }

    protected ai(ac<T> ac2) {
        this.br = ac2;
        this.bs = new f1();
    }

    public static <T> ai<T> g(int n2) {
        return new ai<T>(n2, new f1());
    }

    public static <T> ai<T> a(int n2, f0 f02) {
        return new ai<T>(n2, f02);
    }

    public static <T> ai<T> a(ac<T> ac2) {
        return new ai<T>(ac2);
    }

    public int size() {
        return this.br.size();
    }

    public T b(double[] dArray, T t2) {
        long[] lArray = new long[dArray.length];
        this.bs.a(dArray, lArray);
        return this.br.a(lArray, t2);
    }

    public boolean b(double ... dArray) {
        long[] lArray = new long[dArray.length];
        this.bs.a(dArray, lArray);
        return this.br.c(lArray);
    }

    public T c(double ... dArray) {
        long[] lArray = new long[dArray.length];
        this.bs.a(dArray, lArray);
        return this.br.d(lArray);
    }

    public T d(double ... dArray) {
        long[] lArray = new long[dArray.length];
        this.bs.a(dArray, lArray);
        return this.br.e(lArray);
    }

    public al<T> bv() {
        return new al<T>(this.br.bm(), this.br.bn(), this.bs);
    }

    public ao<T> a(double[] dArray, double[] dArray2) {
        long[] lArray = new long[dArray.length];
        long[] lArray2 = new long[dArray2.length];
        this.bs.a(dArray, lArray);
        this.bs.a(dArray2, lArray2);
        return new ao(this.br.c(lArray, lArray2), this.br.bn(), this.bs);
    }

    public ap<T> a(double d2, double ... dArray) {
        return this.a(d2, (k)l.ac, dArray);
    }

    public ap<T> a(double d2, k k2, double ... dArray) {
        if (k2 == null) {
            k2 = l.ac;
        }
        long[] lArray = new long[dArray.length];
        this.bs.a(dArray, lArray);
        ab<T> ab2 = this.br.a(d2, k2, lArray);
        return new ap<T>(ab2, this.br, this.bs);
    }

    public int bn() {
        return this.br.bn();
    }

    public an<T> a(int n2, double ... dArray) {
        long[] lArray = new long[dArray.length];
        this.bs.a(dArray, lArray);
        af<T> af2 = this.br.a(n2, (k)l.ac, null, lArray);
        return new an<T>(af2, this.br.bn(), this.bs);
    }

    public an<T> a(int n2, k k2, double ... dArray) {
        long[] lArray = new long[dArray.length];
        this.bs.a(dArray, lArray);
        af<T> af2 = this.br.a(n2, k2, null, lArray);
        return new an<T>(af2, this.br.bn(), this.bs);
    }

    public T b(double[] dArray, double[] dArray2) {
        long[] lArray = new long[dArray.length];
        long[] lArray2 = new long[dArray2.length];
        this.bs.a(dArray, lArray);
        this.bs.a(dArray2, lArray2);
        return (T)this.br.d(lArray, lArray2);
    }

    public List<ak<T>> c(double[] dArray, double[] dArray2) {
        return this.a(dArray, dArray2, Integer.MAX_VALUE, null, t2 -> new ak(A.p(t2.ae()), t2.ag()));
    }

    public <R> List<R> a(double[] dArray, double[] dArray2, int n2, y y2, z1<T, R> z12) {
        long[] lArray = new long[dArray.length];
        long[] lArray2 = new long[dArray2.length];
        this.bs.a(dArray, lArray2);
        this.bs.a(dArray2, lArray);
        return this.br.a(lArray2, lArray, n2, y2, z12);
    }

    public void clear() {
        this.br.clear();
    }

    public ac<T> bw() {
        return this.br;
    }

    public f0 bx() {
        return this.bs;
    }

    public String u() {
        return this.br.u();
    }

    public String toString() {
        return this.br.toString();
    }

    public D bk() {
        return this.br.bk();
    }

    public T c(double[] dArray, T t2) {
        T t3 = this.c(dArray);
        return t3 == null ? t2 : t3;
    }

    public T d(double[] dArray, T t2) {
        long[] lArray = new long[dArray.length];
        this.bs.a(dArray, lArray);
        return this.br.d(lArray, t2);
    }

    public boolean e(double[] dArray, T t2) {
        long[] lArray = new long[dArray.length];
        this.bs.a(dArray, lArray);
        return this.br.e(lArray, t2);
    }

    public boolean a(double[] dArray, T t2, T t3) {
        long[] lArray = new long[dArray.length];
        this.bs.a(dArray, lArray);
        return this.br.a(lArray, t2, t3);
    }

    public T f(double[] dArray, T t2) {
        long[] lArray = new long[dArray.length];
        this.bs.a(dArray, lArray);
        return this.br.f(lArray, t2);
    }

    public T a(double[] dArray, Function<double[], ? extends T> function) {
        long[] lArray2 = new long[dArray.length];
        this.bs.a(dArray, lArray2);
        return (T)this.br.a(lArray2, (long[] lArray) -> function.apply(dArray));
    }

    public T a(double[] dArray, BiFunction<double[], ? super T, ? extends T> biFunction) {
        long[] lArray2 = new long[dArray.length];
        this.bs.a(dArray, lArray2);
        return (T)this.br.a(lArray2, (long[] lArray, ? super T object) -> biFunction.apply(dArray, (Object)object));
    }

    public T b(double[] dArray, BiFunction<double[], ? super T, ? extends T> biFunction) {
        long[] lArray2 = new long[dArray.length];
        this.bs.a(dArray, lArray2);
        return (T)this.br.b(lArray2, (long[] lArray, ? super T object) -> biFunction.apply(dArray, (Object)object));
    }
}

