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

final class tR
extends Record {
    private final Block dnI;
    private final double dnJ;

    tR(Block block, double d2) {
        this.dnI = block;
        this.dnJ = d2;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{tR.class, "block;heightAboveFeet", "dnI", "dnJ"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{tR.class, "block;heightAboveFeet", "dnI", "dnJ"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{tR.class, "block;heightAboveFeet", "dnI", "dnJ"}, this, object);
    }

    public Block JI() {
        return this.dnI;
    }

    public double NG() {
        return this.dnJ;
    }
}

