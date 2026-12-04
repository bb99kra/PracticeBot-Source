/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.block.Block
 */
package com.sheldera.practicebot.x;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.UUID;
import org.bukkit.block.Block;

final class pU
extends Record {
    private final UUID cFW;
    private final int cFX;
    private final int cFY;
    private final int cFZ;

    private pU(UUID uUID, int n2, int n3, int n4) {
        this.cFW = uUID;
        this.cFX = n2;
        this.cFY = n3;
        this.cFZ = n4;
    }

    static pU o(Block block) {
        return new pU(block.getWorld().getUID(), block.getX(), block.getY(), block.getZ());
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{pU.class, "worldId;x;y;z", "cFW", "cFX", "cFY", "cFZ"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{pU.class, "worldId;x;y;z", "cFW", "cFX", "cFY", "cFZ"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{pU.class, "worldId;x;y;z", "cFW", "cFX", "cFY", "cFZ"}, this, object);
    }

    public UUID Da() {
        return this.cFW;
    }

    public int Gp() {
        return this.cFX;
    }

    public int Gq() {
        return this.cFY;
    }

    public int Gr() {
        return this.cFZ;
    }
}

