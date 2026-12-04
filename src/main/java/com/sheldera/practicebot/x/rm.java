/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.entity.Player
 */
package com.sheldera.practicebot.x;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.UUID;
import org.bukkit.Location;
import org.bukkit.entity.Player;

public final class rm
extends Record {
    private final UUID cOY;
    private final UUID cOZ;
    private final double cPa;
    private final double cPb;
    private final double cPc;
    private final int cPd;
    private final int cPe;
    private final int cPf;

    public rm(UUID uUID, UUID uUID2, double d2, double d3, double d4, int n2, int n3, int n4) {
        this.cOY = uUID;
        this.cOZ = uUID2;
        this.cPa = d2;
        this.cPb = d3;
        this.cPc = d4;
        this.cPd = n2;
        this.cPe = n3;
        this.cPf = n4;
    }

    static rm H(Player player) {
        if (player == null || player.getWorld() == null) {
            return null;
        }
        Location location = player.getLocation();
        return new rm(player.getUniqueId(), player.getWorld().getUID(), location.getX(), location.getY(), location.getZ(), location.getBlockX(), location.getBlockY(), location.getBlockZ());
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{rm.class, "entityId;worldId;x;y;z;blockX;blockY;blockZ", "cOY", "cOZ", "cPa", "cPb", "cPc", "cPd", "cPe", "cPf"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{rm.class, "entityId;worldId;x;y;z;blockX;blockY;blockZ", "cOY", "cOZ", "cPa", "cPb", "cPc", "cPd", "cPe", "cPf"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{rm.class, "entityId;worldId;x;y;z;blockX;blockY;blockZ", "cOY", "cOZ", "cPa", "cPb", "cPc", "cPd", "cPe", "cPf"}, this, object);
    }

    public UUID IK() {
        return this.cOY;
    }

    public UUID Da() {
        return this.cOZ;
    }

    public double x() {
        return this.cPa;
    }

    public double y() {
        return this.cPb;
    }

    public double z() {
        return this.cPc;
    }

    public int IL() {
        return this.cPd;
    }

    public int IM() {
        return this.cPe;
    }

    public int IN() {
        return this.cPf;
    }
}

