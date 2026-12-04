/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.K;
import com.sheldera.practicebot.x.w0;
import com.sheldera.practicebot.x.x0;
import com.sheldera.practicebot.x.x1;
import java.util.Arrays;
import java.util.Comparator;
import java.util.NoSuchElementException;
import java.util.function.Supplier;

public class w1<T>
implements w0<T> {
    private static final int dy = 16;
    private final x0<T> dz;
    Supplier<T> ds;
    private T[] dn;
    private int size = 0;

    private w1(int n2, x0<T> x02, Supplier<T> supplier) {
        this.dn = new Object[n2];
        this.dz = x02;
        this.ds = supplier;
    }

    public static <T extends Comparable<T>> w1<T> b(Supplier<T> supplier) {
        return new w1(16, new x1(Comparable::compareTo), supplier);
    }

    public static <T> w1<T> a(Comparator<T> comparator, Supplier<T> supplier) {
        return new w1<T>(16, new x1<T>(comparator), supplier);
    }

    public static <T> w1<T> a(x0<T> x02, Supplier<T> supplier) {
        return new w1<T>(16, x02, supplier);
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
                return this.dz.less(this.dn[n7], this.dn[n7 + 1]) ? n7 : n7 + 1;
            }
            return n7;
        }
        if (n6 + 1 < n5) {
            n4 = n6 + (this.dz.less(this.dn[n6], this.dn[n6 + 1]) ? 0 : 1);
            n3 = (n6 += 2) + 1 < n5 ? (this.dz.less(this.dn[n6], this.dn[n6 + 1]) ? n6 : n6 + 1) : (n6 < n5 ? n6 : n2 * 2 + 1);
        } else {
            n4 = n6;
            n3 = (n6 += 2) < n5 ? n6 : n2 * 2 + 1;
        }
        return this.dz.less(this.dn[n4], this.dn[n3]) ? n4 : n3;
    }

    private int ah(int n2) {
        int n3;
        int n4;
        int n5 = this.S();
        int n6 = n2 * 4;
        int n7 = n2 * 2;
        if (n6 >= n5) {
            if (n7 + 1 < n5) {
                return this.dz.less(this.dn[n7], this.dn[n7 + 1]) ? n7 + 1 : n7;
            }
            return n7;
        }
        if (n6 + 1 < n5) {
            n4 = n6 + (this.dz.less(this.dn[n6], this.dn[n6 + 1]) ? 1 : 0);
            n3 = (n6 += 2) + 1 < n5 ? (this.dz.less(this.dn[n6], this.dn[n6 + 1]) ? n6 + 1 : n6) : (n6 < n5 ? n6 : n2 * 2 + 1);
        } else {
            n4 = n6;
            n3 = (n6 += 2) < n5 ? n6 : n2 * 2 + 1;
        }
        return this.dz.less(this.dn[n4], this.dn[n3]) ? n3 : n4;
    }

    private void ac(int n2) {
        while (this.y(n2)) {
            int n3 = n2;
            if (w1.ad(n3)) {
                n2 = this.ag(n3);
                if (this.dz.less(this.dn[n2], this.dn[n3])) {
                    this.b(n2, n3);
                    if (this.c(n2, n3)) {
                        if (this.dz.less(this.dn[n2], this.dn[this.z(n2)])) continue;
                        this.b(n2, this.z(n2));
                        continue;
                    }
                    return;
                }
                return;
            }
            n2 = this.ah(n3);
            if (!this.dz.less(this.dn[n2], this.dn[n3])) {
                this.b(n2, n3);
                if (this.c(n2, n3)) {
                    if (!this.dz.less(this.dn[n2], this.dn[this.z(n2)])) continue;
                    this.b(n2, this.z(n2));
                    continue;
                }
                return;
            }
            return;
        }
    }

    private void ai(int n2) {
        if (w1.ad(n2)) {
            if (!this.dz.less(this.dn[n2], this.dn[this.z(n2)])) {
                this.b(n2, this.z(n2));
                this.ak(this.z(n2));
            } else {
                this.aj(n2);
            }
        } else if (this.dz.less(this.dn[n2], this.dn[this.z(n2)])) {
            this.b(n2, this.z(n2));
            this.aj(this.z(n2));
        } else {
            this.ak(n2);
        }
    }

    private void aj(int n2) {
        while (this.ae(n2) && this.dz.less(this.dn[n2], this.dn[this.af(n2)])) {
            this.b(n2, this.af(n2));
            n2 = this.af(n2);
        }
    }

    private void ak(int n2) {
        while (this.ae(n2) && !this.dz.less(this.dn[n2], this.dn[this.af(n2)])) {
            this.b(n2, this.af(n2));
            n2 = this.af(n2);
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
        this.ai(this.size);
    }

    @Override
    public T X() {
        T t2 = this.dn[this.S()];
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
    public void Z() {
        int n2;
        if (this.size == 0) {
            throw new NoSuchElementException();
        }
        if (this.size <= 2) {
            --this.size;
            return;
        }
        int n3 = n2 = this.dz.less(this.dn[2], this.dn[3]) ? 3 : 2;
        if (this.size == 3) {
            --this.size;
            if (n2 == 2) {
                this.b(2, 3);
            }
            return;
        }
        int n4 = this.S();
        this.b(n2, n4 - 1);
        --this.size;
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
        return this.dz.less(this.dn[2], this.dn[3]) ? this.dn[3] : this.dn[2];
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

