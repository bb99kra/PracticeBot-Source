/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.aq;
import java.util.function.Supplier;

public class Q<T> {
    public static int ez = aq.h1;
    private final T[] eA;
    private int eB;
    private final Supplier<T> eC;

    private Q(int n2, Supplier<T> supplier) {
        this.eC = supplier != null ? supplier : () -> null;
        int n3 = aq.j1 ? n2 : 0;
        this.eA = new Object[n3];
    }

    public static <T> Q<T> c(Supplier<T> supplier) {
        return new Q<T>(ez, supplier);
    }

    public static <T> Q<T> a(int n2, Supplier<T> supplier) {
        return new Q<T>(n2, supplier);
    }

    public T get() {
        return this.eB > 0 ? this.eA[--this.eB] : this.eC.get();
    }

    public void p(T t2) {
        if (this.eB < this.eA.length) {
            this.eA[this.eB++] = t2;
        }
    }
}

