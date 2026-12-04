/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import java.util.Arrays;
import java.util.Collection;
import java.util.function.Supplier;

public class jQ {
    private final Runnable btD;
    private final Supplier<Boolean> btE;
    private final Runnable btF;

    public jQ(Supplier<Boolean> supplier, Runnable runnable, Runnable runnable2) {
        this.btE = supplier;
        this.btD = runnable;
        this.btF = runnable2;
    }

    public boolean rx() {
        return this.btE.get();
    }

    public void ry() {
        this.btF.run();
    }

    public void run() {
        this.btD.run();
    }

    public static jQ g(Collection<jQ> collection) {
        if (collection.isEmpty()) {
            return jQ.rA();
        }
        return jQ.a(() -> collection.stream().allMatch(jQ2 -> jQ2 == null || jQ2.rx()), () -> collection.forEach(jQ::run), () -> collection.forEach(jQ::ry));
    }

    public static jQ a(jQ ... jQArray) {
        return jQ.g(Arrays.asList(jQArray));
    }

    public static jQ a(Supplier<Boolean> supplier, Runnable runnable, Runnable runnable2) {
        return new jQ(supplier, runnable, runnable2);
    }

    public static jQ rz() {
        return jQ.a(() -> false, () -> {}, () -> {});
    }

    public static jQ rA() {
        return jQ.a(() -> true, () -> {}, () -> {});
    }
}

