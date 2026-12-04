/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.rm;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

final class rn
extends Record {
    final int cPg;
    final rm cPh;
    final rm cPi;

    rn(int n2, rm rm2, rm rm3) {
        this.cPg = n2;
        this.cPh = rm2;
        this.cPi = rm3;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{rn.class, "tick;bot;target", "cPg", "cPh", "cPi"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{rn.class, "tick;bot;target", "cPg", "cPh", "cPi"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{rn.class, "tick;bot;target", "cPg", "cPh", "cPi"}, this, object);
    }

    public int IO() {
        return this.cPg;
    }

    public rm IP() {
        return this.cPh;
    }

    public rm IQ() {
        return this.cPi;
    }
}

