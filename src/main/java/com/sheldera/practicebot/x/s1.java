/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.K;
import com.sheldera.practicebot.x.s0;
import com.sheldera.practicebot.x.t0;
import com.sheldera.practicebot.x.t1;
import java.util.Arrays;
import java.util.NoSuchElementException;
import java.util.function.Supplier;

public class s1<T>
implements s0<T> {
    private static final int dq = 16;
    private final t0<T> dr;
    Supplier<T> ds;
    private T[] dn;
    private int size = 0;

    private s1(int n2, t0<T> t02, Supplier<T> supplier) {
        this.dn = new Object[n2];
        this.dr = t02;
        this.ds = supplier;
    }

    public static <T extends Comparable<T>> s1<T> a(Supplier<T> supplier) {
        return new s1(16, new t1(Comparable::compareTo), supplier);
    }

    public static <T> s1<T> a(t0<T> t02, Supplier<T> supplier) {
        return new s1<T>(16, t02, supplier);
    }

    private boolean y(int n2) {
        return n2 * 2 <= this.size;
    }

    private void b(int n2, int n3) {
        T t2 = this.dn[n2];
        this.dn[n2] = this.dn[n3];
        this.dn[n3] = t2;
    }

    private int z(int n2) {
        return n2 >> 1;
    }

    private boolean aa(int n2) {
        return n2 >> 1 > 0;
    }

    private int ab(int n2) {
        int n3 = n2 * 2;
        int n4 = this.S();
        if (n3 + 1 < n4) {
            return n3 + (this.dr.less(this.dn[n3], this.dn[n3 + 1]) ? 0 : 1);
        }
        return n3;
    }

    private void ac(int n2) {
        while (this.y(n2)) {
            int n3 = n2;
            if (this.dr.less(this.dn[n2 = this.ab(n3)], this.dn[n3])) {
                this.b(n2, n3);
                continue;
            }
            return;
        }
    }

    private void a(int n2, T t2) {
        this.b(n2, t2);
    }

    private void b(int n2, T t2) {
        while (this.aa(n2) && this.dr.less(t2, this.dn[this.z(n2)])) {
            this.b(n2, this.z(n2));
            n2 = this.z(n2);
        }
    }

    private int S() {
        return this.size + 1;
    }

    @Override
    public void n(T t2) {
        if (this.size == 0) {
            this.dn[1] = t2;
            ++this.size;
            return;
        }
        if (this.size + 2 >= this.dn.length) {
            this.dn = Arrays.copyOf(this.dn, this.dn.length * 2);
        }
        ++this.size;
        this.dn[this.size] = t2;
        this.a(this.size, t2);
    }

    @Override
    public T X() {
        T t2 = this.dn[this.S()];
        this.dn[this.S()] = null;
        return t2 != null ? t2 : this.ds.get();
    }

    @Override
    public void T() {
        if (this.size == 0) {
            throw new NoSuchElementException();
        }
        --this.size;
        if (this.size == 0) {
            return;
        }
        this.b(1, this.S());
        this.ac(1);
    }

    @Override
    public T V() {
        if (this.size < 1) {
            throw new NoSuchElementException();
        }
        return this.dn[1];
    }

    @Override
    public int size() {
        return this.size;
    }

    @Override
    public boolean isEmpty() {
        return this.size == 0;
    }

    public String G() {
        K k2 = new K();
        int n2 = 2;
        for (int i2 = 1; i2 <= this.size; ++i2) {
            if (i2 % n2 == 0) {
                k2.aT();
                n2 *= 2;
            }
            k2.b(this.dn[i2] + "   ");
        }
        k2.aT();
        return k2.toString();
    }

    @Override
    public void clear() {
        this.size = 0;
    }
}

