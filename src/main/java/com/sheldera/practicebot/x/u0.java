/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.K;
import com.sheldera.practicebot.x.u1;
import com.sheldera.practicebot.x.v0;
import com.sheldera.practicebot.x.v1;
import java.util.Arrays;
import java.util.Comparator;
import java.util.NoSuchElementException;

public class u0<T>
implements v1<T> {
    private static final int dv = 16;
    private T[] dn;
    private int size = 0;
    private final u1<T> dw;

    private u0(int n2, u1<T> u12) {
        this.dn = new Object[n2];
        this.dw = u12;
    }

    public static <T extends Comparable<T>> u0<T> Y() {
        return new u0(16, new v0(Comparable::compareTo));
    }

    public static <T> u0<T> a(Comparator<T> comparator) {
        return new u0<T>(16, new v0<T>(comparator));
    }

    public static <T> u0<T> a(u1<T> u12) {
        return new u0<T>(16, u12);
    }

    private static boolean ad(int n2) {
        return (Integer.numberOfLeadingZeros(n2) & 1) != 0;
    }

    private boolean y(int n2) {
        return n2 * 2 <= this.size;
    }

    private boolean c(int n2, int n3) {
        return n2 >> 2 == n3;
    }

    private void b(int n2, int n3) {
        T t2 = this.dn[n2];
        this.dn[n2] = this.dn[n3];
        this.dn[n3] = t2;
    }

    private int z(int n2) {
        return n2 >> 1;
    }

    private boolean ae(int n2) {
        return n2 >> 2 > 0;
    }

    private int af(int n2) {
        return n2 >> 2;
    }

    private int ag(int n2) {
        int n3;
        int n4;
        int n5 = this.S();
        int n6 = n2 * 4;
        int n7 = n2 * 2;
        if (n6 >= n5) {
            if (n7 + 1 < n5) {
                return this.dw.less(this.dn[n7], this.dn[n7 + 1]) ? n7 : n7 + 1;
            }
            return n7;
        }
        if (n6 + 1 < n5) {
            n4 = n6 + (this.dw.less(this.dn[n6], this.dn[n6 + 1]) ? 0 : 1);
            n3 = (n6 += 2) + 1 < n5 ? (this.dw.less(this.dn[n6], this.dn[n6 + 1]) ? n6 : n6 + 1) : (n6 < n5 ? n6 : n2 * 2 + 1);
        } else {
            n4 = n6;
            n3 = (n6 += 2) < n5 ? n6 : n2 * 2 + 1;
        }
        return this.dw.less(this.dn[n4], this.dn[n3]) ? n4 : n3;
    }

    private int ah(int n2) {
        int n3;
        int n4;
        int n5 = this.S();
        int n6 = n2 * 4;
        int n7 = n2 * 2;
        if (n6 >= n5) {
            if (n7 + 1 < n5) {
                return this.dw.less(this.dn[n7], this.dn[n7 + 1]) ? n7 + 1 : n7;
            }
            return n7;
        }
        if (n6 + 1 < n5) {
            n4 = n6 + (this.dw.less(this.dn[n6], this.dn[n6 + 1]) ? 1 : 0);
            n3 = (n6 += 2) + 1 < n5 ? (this.dw.less(this.dn[n6], this.dn[n6 + 1]) ? n6 + 1 : n6) : (n6 < n5 ? n6 : n2 * 2 + 1);
        } else {
            n4 = n6;
            n3 = (n6 += 2) < n5 ? n6 : n2 * 2 + 1;
        }
        return this.dw.less(this.dn[n4], this.dn[n3]) ? n3 : n4;
    }

    private void ac(int n2) {
        while (this.y(n2)) {
            int n3 = n2;
            if (u0.ad(n3)) {
                n2 = this.ag(n3);
                if (this.dw.less(this.dn[n2], this.dn[n3])) {
                    this.b(n2, n3);
                    if (this.c(n2, n3)) {
                        if (this.dw.less(this.dn[n2], this.dn[this.z(n2)])) continue;
                        this.b(n2, this.z(n2));
                        continue;
                    }
                    return;
                }
                return;
            }
            n2 = this.ah(n3);
            if (!this.dw.less(this.dn[n2], this.dn[n3])) {
                this.b(n2, n3);
                if (this.c(n2, n3)) {
                    if (!this.dw.less(this.dn[n2], this.dn[this.z(n2)])) continue;
                    this.b(n2, this.z(n2));
                    continue;
                }
                return;
            }
            return;
        }
    }

    private void a(int n2, T t2) {
        if (u0.ad(n2)) {
            if (!this.dw.less(t2, this.dn[this.z(n2)])) {
                this.dn[n2] = this.dn[this.z(n2)];
                this.c(this.z(n2), t2);
            } else {
                this.b(n2, t2);
            }
        } else if (this.dw.less(t2, this.dn[this.z(n2)])) {
            this.dn[n2] = this.dn[this.z(n2)];
            this.b(this.z(n2), t2);
        } else {
            this.c(n2, t2);
        }
    }

    private void b(int n2, T t2) {
        while (this.ae(n2) && this.dw.less(t2, this.dn[this.af(n2)])) {
            this.dn[n2] = this.dn[this.af(n2)];
            n2 = this.af(n2);
        }
        this.dn[n2] = t2;
    }

    private void c(int n2, T t2) {
        while (this.ae(n2) && !this.dw.less(t2, this.dn[this.af(n2)])) {
            this.dn[n2] = this.dn[this.af(n2)];
            n2 = this.af(n2);
        }
        this.dn[n2] = t2;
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
        if (this.size + 1 >= this.dn.length) {
            this.dn = Arrays.copyOf(this.dn, this.dn.length * 2);
        }
        ++this.size;
        this.a(this.size, t2);
    }

    @Override
    public void T() {
        if (this.size == 0) {
            throw new NoSuchElementException();
        }
        int n2 = this.S();
        T t2 = this.dn[n2 - 1];
        this.dn[n2 - 1] = null;
        --this.size;
        if (this.size == 0) {
            return;
        }
        this.dn[1] = t2;
        this.ac(1);
    }

    @Override
    public void Z() {
        int n2;
        if (this.size == 0) {
            throw new NoSuchElementException();
        }
        if (this.size == 1) {
            --this.size;
            this.dn[1] = null;
            return;
        }
        if (this.size == 2) {
            --this.size;
            this.dn[2] = null;
            return;
        }
        int n3 = n2 = this.dw.less(this.dn[2], this.dn[3]) ? 3 : 2;
        if (this.size == 3) {
            --this.size;
            if (n2 == 2) {
                this.dn[2] = this.dn[3];
            }
            this.dn[3] = null;
            return;
        }
        int n4 = this.S();
        T t2 = this.dn[n4 - 1];
        this.dn[n4 - 1] = null;
        --this.size;
        this.dn[n2] = t2;
        this.ac(n2);
    }

    @Override
    public T V() {
        if (this.size < 1) {
            throw new NoSuchElementException();
        }
        return this.dn[1];
    }

    @Override
    public T aA() {
        if (this.size < 1) {
            throw new NoSuchElementException();
        }
        if (this.size == 1) {
            return this.dn[1];
        }
        if (this.size == 2) {
            return this.dn[2];
        }
        return this.dw.less(this.dn[2], this.dn[3]) ? this.dn[3] : this.dn[2];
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
        if (this.dn.length > 16) {
            this.dn = new Object[16];
        } else {
            Arrays.fill(this.dn, null);
        }
    }
}

