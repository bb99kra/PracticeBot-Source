/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 */
package com.sheldera.practicebot.x;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.UUID;
import org.bukkit.Location;

final class rv
extends Record {
    private final UUID cPT;
    private final UUID cPU;
    private final Location cPV;
    private final long cPW;

    rv(UUID uUID, UUID uUID2, Location location, long l2) {
        this.cPT = uUID;
        this.cPU = uUID2;
        this.cPV = location;
        this.cPW = l2;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{rv.class, "crystalId;worldId;location;expiresAtMillis", "cPT", "cPU", "cPV", "cPW"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{rv.class, "crystalId;worldId;location;expiresAtMillis", "cPT", "cPU", "cPV", "cPW"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{rv.class, "crystalId;worldId;location;expiresAtMillis", "cPT", "cPU", "cPV", "cPW"}, this, object);
    }

    public UUID Jc() {
        return this.cPT;
    }

    public UUID Da() {
        return this.cPU;
    }

    public Location DY() {
        return this.cPV;
    }

    public long Jb() {
        return this.cPW;
    }
}

