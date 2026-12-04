/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.block.Block
 *  org.bukkit.block.BlockFace
 */
package com.sheldera.practicebot.x;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import org.bukkit.Location;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;

final class pW
extends Record {
    private final Block cGd;
    private final BlockFace cGe;
    private final Location cGf;

    pW(Block block, BlockFace blockFace, Location location) {
        this.cGd = block;
        this.cGe = blockFace;
        this.cGf = location;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{pW.class, "clickedBlock;clickedFace;hitPoint", "cGd", "cGe", "cGf"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{pW.class, "clickedBlock;clickedFace;hitPoint", "cGd", "cGe", "cGf"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{pW.class, "clickedBlock;clickedFace;hitPoint", "cGd", "cGe", "cGf"}, this, object);
    }

    public Block Gm() {
        return this.cGd;
    }

    public BlockFace Gn() {
        return this.cGe;
    }

    public Location Gs() {
        return this.cGf;
    }
}

