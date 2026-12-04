/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

final class nX
extends Record {
    private final String cqi;
    private final String cqj;
    private final String cqk;

    nX(String string, String string2, String string3) {
        this.cqi = string;
        this.cqj = string2;
        this.cqk = string3;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{nX.class, "code;installation;version", "cqi", "cqj", "cqk"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{nX.class, "code;installation;version", "cqi", "cqj", "cqk"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{nX.class, "code;installation;version", "cqi", "cqj", "cqk"}, this, object);
    }

    public String Au() {
        return this.cqi;
    }

    public String Av() {
        return this.cqj;
    }

    public String Aw() {
        return this.cqk;
    }
}

