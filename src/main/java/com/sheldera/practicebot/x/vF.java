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

final class vF
extends Record {
    private final Block dDq;
    private final double dDr;

    vF(Block block, double d2) {
        this.dDq = block;
        this.dDr = d2;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{vF.class, "block;score", "dDq", "dDr"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{vF.class, "block;score", "dDq", "dDr"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{vF.class, "block;score", "dDq", "dDr"}, this, object);
    }

    public Block JI() {
        return this.dDq;
    }

    public double Dk() {
        return this.dDr;
    }
}

