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

final class vz
extends Record {
    private final Block dDh;
    private final int dDi;

    vz(Block block, int n2) {
        this.dDh = block;
        this.dDi = n2;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{vz.class, "waterCell;ticksUntilImpact", "dDh", "dDi"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{vz.class, "waterCell;ticksUntilImpact", "dDh", "dDi"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{vz.class, "waterCell;ticksUntilImpact", "dDh", "dDi"}, this, object);
    }

    public Block QU() {
        return this.dDh;
    }

    public int QV() {
        return this.dDi;
    }
}

