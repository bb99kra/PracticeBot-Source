/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

final class nS
extends Record {
    private final boolean coR;
    private final String coS;
    private final String coT;
    private final String coU;

    private nS(boolean bl2, String string, String string2, String string3) {
        this.coR = bl2;
        this.coS = string;
        this.coT = string2;
        this.coU = string3;
    }

    static nS v(String string, String string2) {
        return new nS(true, null, string, string2);
    }

    static nS cE(String string) {
        return new nS(false, string, null, "");
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{nS.class, "success;error;responseBody;proof", "coR", "coS", "coT", "coU"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{nS.class, "success;error;responseBody;proof", "coR", "coS", "coT", "coU"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{nS.class, "success;error;responseBody;proof", "coR", "coS", "coT", "coU"}, this, object);
    }

    public boolean Ar() {
        return this.coR;
    }

    public String As() {
        return this.coS;
    }

    public String At() {
        return this.coT;
    }

    public String Aq() {
        return this.coU;
    }
}

