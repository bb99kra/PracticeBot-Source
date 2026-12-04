/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.block.Block
 *  org.bukkit.entity.EnderCrystal
 */
package com.sheldera.practicebot.x;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import org.bukkit.block.Block;
import org.bukkit.entity.EnderCrystal;

final class rB
extends Record {
    private final EnderCrystal cQv;
    private final Block cQw;

    rB(EnderCrystal enderCrystal, Block block) {
        this.cQv = enderCrystal;
        this.cQw = block;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{rB.class, "crystal;base", "cQv", "cQw"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{rB.class, "crystal;base", "cQv", "cQw"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{rB.class, "crystal;base", "cQv", "cQw"}, this, object);
    }

    public EnderCrystal Jj() {
        return this.cQv;
    }

    public Block Jk() {
        return this.cQw;
    }
}

