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

final class rK
extends Record {
    private final Block cRN;
    private final double cRO;

    rK(Block block, double d2) {
        this.cRN = block;
        this.cRO = d2;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{rK.class, "block;cheapScore", "cRN", "cRO"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{rK.class, "block;cheapScore", "cRN", "cRO"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{rK.class, "block;cheapScore", "cRN", "cRO"}, this, object);
    }

    public Block JI() {
        return this.cRN;
    }

    public double JJ() {
        return this.cRO;
    }
}

