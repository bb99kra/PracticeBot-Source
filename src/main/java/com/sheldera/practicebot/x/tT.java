/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

final class tT
extends Record {
    private final int doa;
    private final int dob;
    private final int doc;

    tT(int n2, int n3, int n4) {
        this.doa = n2;
        this.dob = n3;
        this.doc = n4;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{tT.class, "x;y;z", "doa", "dob", "doc"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{tT.class, "x;y;z", "doa", "dob", "doc"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{tT.class, "x;y;z", "doa", "dob", "doc"}, this, object);
    }

    public int Gp() {
        return this.doa;
    }

    public int Gq() {
        return this.dob;
    }

    public int Gr() {
        return this.doc;
    }
}

