/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.block.Block
 */
package com.sheldera.practicebot.x;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import org.bukkit.block.Block;

final class sn
extends Record {
    private final Block cVY;
    private final double cVZ;

    sn(Block block, double d2) {
        this.cVY = block;
        this.cVZ = d2;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{sn.class, "block;surfaceY", "cVY", "cVZ"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{sn.class, "block;surfaceY", "cVY", "cVZ"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{sn.class, "block;surfaceY", "cVY", "cVZ"}, this, object);
    }

    public Block JI() {
        return this.cVY;
    }

    public double KS() {
        return this.cVZ;
    }
}

