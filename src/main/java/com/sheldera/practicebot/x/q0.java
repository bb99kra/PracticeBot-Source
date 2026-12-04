/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.K;
import com.sheldera.practicebot.x.q1;
import com.sheldera.practicebot.x.r0;
import com.sheldera.practicebot.x.r1;
import java.util.Arrays;
import java.util.NoSuchElementException;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class q0<T>
implements r1<T> {
    private static final int dm = 16;
    private T[] dn;
    private int size = 0;
    private final q1<T> do;

    private q0(int n2, q1<T> q12) {
        this.dn = new Object[n2];
        this.do = q12;
    }

    public static <T extends Comparable<T>> q0<T> R() {
        return new q0(16, new r0(Comparable::compareTo));
    }

    public static <T> q0<T> a(q1<T> q12) {
        return new q0<T>(16, q12);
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
            return n3 + (this.do.less(this.dn[n3], this.dn[n3 + 1]) ? 0 : 1);
        }
        return n3;
    }

    private void ac(int n2) {
        while (this.y(n2)) {
            int n3 = n2;
            if (this.do.less(this.dn[n2 = this.ab(n3)], this.dn[n3])) {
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
        while (this.aa(n2) && this.do.less(t2, this.dn[this.z(n2)])) {
            this.dn[n2] = this.dn[this.z(n2)];
            n2 = this.z(n2);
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
        if (this.dn.length > 16) {
            this.dn = new Object[16];
        } else {
            Arrays.fill(this.dn, null);
        }
    }
}

