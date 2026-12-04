/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.t;
import java.util.Comparator;

public class v<T>
extends t<T> {
    public static final Comparator<v<?>> aq = (v2, v3) -> {
        double d2 = v2.ar - v3.ar;
        return d2 > 0.0 ? 1 : (d2 < 0.0 ? -1 : 0);
    };
    private double ar;

    public v(long[] lArray, T t2, double d2) {
        super(lArray, t2);
        this.ar = d2;
    }

    public v(t<T> t2, double d2) {
        super(t2);
        this.ar = d2;
    }

    public v(v<T> v2) {
        super(v2);
        this.ar = v2.bb();
    }

    public void a(long[] lArray, T t2, double d2) {
        System.arraycopy(lArray, 0, this.ae(), 0, this.ae().length);
        this.a(t2, d2);
    }

    public void a(t<T> t2, double d2) {
        super.c(t2.ag());
        System.arraycopy(t2.ae(), 0, this.ae(), 0, this.ae().length);
        this.ar = d2;
    }

    public void a(T t2, double d2) {
        super.c(t2);
        this.ar = d2;
    }

    public void clear() {
        this.ar = Double.MAX_VALUE;
    }

    public double bb() {
        return this.ar;
    }

    public void b(double d2) {
        this.ar = d2;
    }

    @Override
    public String toString() {
        return super.toString() + " dist=" + this.ar;
    }
}

