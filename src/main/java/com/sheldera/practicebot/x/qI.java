/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.ud;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

final class qI
extends Record {
    private final ud cKN;
    private final long cKO;

    qI(ud ud2, long l2) {
        this.cKN = ud2;
        this.cKO = l2;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{qI.class, "npc;deadlineMillis", "cKN", "cKO"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{qI.class, "npc;deadlineMillis", "cKN", "cKO"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{qI.class, "npc;deadlineMillis", "cKN", "cKO"}, this, object);
    }

    public ud Hn() {
        return this.cKN;
    }

    public long Ho() {
        return this.cKO;
    }
}

