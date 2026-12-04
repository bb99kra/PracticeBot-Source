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

final class ru
extends Record {
    private final UUID cPQ;
    private final Location cPR;
    private final long cPS;

    ru(UUID uUID, Location location, long l2) {
        this.cPQ = uUID;
        this.cPR = location;
        this.cPS = l2;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{ru.class, "worldId;location;expiresAtMillis", "cPQ", "cPR", "cPS"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{ru.class, "worldId;location;expiresAtMillis", "cPQ", "cPR", "cPS"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{ru.class, "worldId;location;expiresAtMillis", "cPQ", "cPR", "cPS"}, this, object);
    }

    public UUID Da() {
        return this.cPQ;
    }

    public Location DY() {
        return this.cPR;
    }

    public long Jb() {
        return this.cPS;
    }
}

