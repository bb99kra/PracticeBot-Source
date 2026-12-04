/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.x;
import java.util.Comparator;

public class w<T>
extends x<T> {
    public static final Comparator<w<?>> as = (w2, w3) -> {
        double d2 = w2.ar - w3.ar;
        return d2 > 0.0 ? 1 : (d2 < 0.0 ? -1 : 0);
    };
    private double ar;

    public w(double[] dArray, T t2, double d2) {
        super(dArray, t2);
        this.ar = d2;
    }

    public w(x<T> x2, double d2) {
        super(x2);
        this.ar = d2;
    }

    public w(w<T> w2) {
        super(w2);
        this.ar = w2.bb();
    }

    public void a(double[] dArray, T t2, double d2) {
        System.arraycopy(dArray, 0, this.bc(), 0, this.bc().length);
        this.a(t2, d2);
    }

    public void a(x<T> x2, double d2) {
        super.c(x2.ag());
        System.arraycopy(x2.bc(), 0, this.bc(), 0, this.bc().length);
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

