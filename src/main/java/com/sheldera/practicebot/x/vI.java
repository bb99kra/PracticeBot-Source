/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.UUID;

final class vI
extends Record {
    private final int dDv;
    private final UUID dDw;

    vI(int n2, UUID uUID) {
        this.dDv = n2;
        this.dDw = uUID;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{vI.class, "npcId;targetId", "dDv", "dDw"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{vI.class, "npcId;targetId", "dDv", "dDw"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{vI.class, "npcId;targetId", "dDv", "dDw"}, this, object);
    }

    public int Gj() {
        return this.dDv;
    }

    public UUID IR() {
        return this.dDw;
    }
}

