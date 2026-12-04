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

final class vY
extends Record {
    private final UUID dJD;
    private final int dJE;
    private final int dJF;
    private final int dJG;

    private vY(UUID uUID, int n2, int n3, int n4) {
        this.dJD = uUID;
        this.dJE = n2;
        this.dJF = n3;
        this.dJG = n4;
    }

    static vY ba(Block block) {
        return new vY(block.getWorld().getUID(), block.getX(), block.getY(), block.getZ());
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{vY.class, "worldId;x;y;z", "dJD", "dJE", "dJF", "dJG"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{vY.class, "worldId;x;y;z", "dJD", "dJE", "dJF", "dJG"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{vY.class, "worldId;x;y;z", "dJD", "dJE", "dJF", "dJG"}, this, object);
    }

    public UUID Da() {
        return this.dJD;
    }

    public int Gp() {
        return this.dJE;
    }

    public int Gq() {
        return this.dJF;
    }

    public int Gr() {
        return this.dJG;
    }
}

