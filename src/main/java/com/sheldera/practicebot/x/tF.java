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

final class tF
extends Record {
    final Location dlj;
    final Block dlk;
    private final BlockFace dll;
    final long dlm;

    tF(Location location, Block block, BlockFace blockFace, long l2) {
        this.dlj = location;
        this.dlk = block;
        this.dll = blockFace;
        this.dlm = l2;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{tF.class, "impactLocation;hitBlock;hitFace;timestampMillis", "dlj", "dlk", "dll", "dlm"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{tF.class, "impactLocation;hitBlock;hitFace;timestampMillis", "dlj", "dlk", "dll", "dlm"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{tF.class, "impactLocation;hitBlock;hitFace;timestampMillis", "dlj", "dlk", "dll", "dlm"}, this, object);
    }

    public Location Np() {
        return this.dlj;
    }

    public Block Ns() {
        return this.dlk;
    }

    public BlockFace Nt() {
        return this.dll;
    }

    public long CB() {
        return this.dlm;
    }
}

