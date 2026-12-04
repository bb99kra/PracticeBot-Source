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

final class wb
extends Record {
    private final Block dJN;
    private final BlockFace dJO;
    private final Location dJP;

    wb(Block block, BlockFace blockFace, Location location) {
        this.dJN = block;
        this.dJO = blockFace;
        this.dJP = location;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{wb.class, "clickedBlock;clickedFace;hitPoint", "dJN", "dJO", "dJP"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{wb.class, "clickedBlock;clickedFace;hitPoint", "dJN", "dJO", "dJP"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{wb.class, "clickedBlock;clickedFace;hitPoint", "dJN", "dJO", "dJP"}, this, object);
    }

    public Block Gm() {
        return this.dJN;
    }

    public BlockFace Gn() {
        return this.dJO;
    }

    public Location Gs() {
        return this.dJP;
    }
}

