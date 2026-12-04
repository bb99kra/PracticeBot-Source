/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.entity.Entity
 */
package com.sheldera.practicebot.x;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.UUID;
import org.bukkit.Location;
import org.bukkit.entity.Entity;

final class ot
extends Record {
    final UUID cwD;
    final double cwE;
    final double cwF;
    final double cwG;

    private ot(UUID uUID, double d2, double d3, double d4) {
        this.cwD = uUID;
        this.cwE = d2;
        this.cwF = d3;
        this.cwG = d4;
    }

    static ot ae(Entity entity) {
        if (entity == null || entity.getWorld() == null) {
            return null;
        }
        Location location = entity.getLocation();
        return new ot(entity.getWorld().getUID(), location.getX(), location.getY(), location.getZ());
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{ot.class, "worldId;x;y;z", "cwD", "cwE", "cwF", "cwG"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{ot.class, "worldId;x;y;z", "cwD", "cwE", "cwF", "cwG"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{ot.class, "worldId;x;y;z", "cwD", "cwE", "cwF", "cwG"}, this, object);
    }

    public UUID Da() {
        return this.cwD;
    }

    public double x() {
        return this.cwE;
    }

    public double y() {
        return this.cwF;
    }

    public double z() {
        return this.cwG;
    }
}

