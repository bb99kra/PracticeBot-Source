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

final class vK
extends Record {
    private final Block dDE;
    private final Block dDF;
    private final double dDG;

    vK(Block block, Block block2, double d2) {
        this.dDE = block;
        this.dDF = block2;
        this.dDG = d2;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{vK.class, "primary;head;overlapFraction", "dDE", "dDF", "dDG"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{vK.class, "primary;head;overlapFraction", "dDE", "dDF", "dDG"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{vK.class, "primary;head;overlapFraction", "dDE", "dDF", "dDG"}, this, object);
    }

    public Block Dv() {
        return this.dDE;
    }

    public Block Ra() {
        return this.dDF;
    }

    public double Rb() {
        return this.dDG;
    }
}

