/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.B;
import com.sheldera.practicebot.x.D;
import com.sheldera.practicebot.x.K;
import com.sheldera.practicebot.x.af;
import com.sheldera.practicebot.x.bu;
import com.sheldera.practicebot.x.bv;
import com.sheldera.practicebot.x.c1;
import com.sheldera.practicebot.x.k1;
import com.sheldera.practicebot.x.t;
import com.sheldera.practicebot.x.y;
import java.util.Iterator;
import java.util.List;

public abstract class bt {
    public static bt p(int n2) {
        return new c1(n2);
    }

    public bt() {
        this.x1();
    }

    protected final void x1() {
    }

    public abstract int size();

    public final void y0() {
        System.out.println("Tree quality");
        System.out.println("============");
        System.out.println(this.y1());
    }

    public abstract D y1();

    public void a(bv bv2) {
        bv2.a(this);
    }

    protected final int q(int n2) {
        return (int)(8.0 * Math.ceil((double)n2 / 8.0));
    }

    public abstract boolean b(long ... var1);

    public abstract boolean c(long ... var1);

    protected final void a(K k2, long[] lArray) {
        k2.c(k1.e(lArray, this.A()));
    }

    public abstract boolean f(long ... var1);

    public abstract String bl();

    public abstract String u();

    public abstract Iterator<long[]> z0();

    public abstract bu m(long[] var1, long[] var2);

    public abstract int z1();

    public abstract int A();

    public abstract af<long[]> b(int var1, long ... var2);

    public abstract boolean n(long[] var1, long[] var2);

    public abstract List<t<Object>> e(long[] var1, long[] var2);

    public abstract <R> List<R> a(long[] var1, long[] var2, int var3, y var4, B<R> var5);
}

