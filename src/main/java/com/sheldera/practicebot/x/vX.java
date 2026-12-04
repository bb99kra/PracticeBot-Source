/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.Material
 *  org.bukkit.block.Block
 *  org.bukkit.block.data.BlockData
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.vZ;
import com.sheldera.practicebot.x.wb;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.block.data.BlockData;

final class vX
extends Record {
    private final vZ dJx;
    private final Block dJy;
    private final wb dJz;
    private final Location dJA;
    private final Material dJB;
    private final BlockData dJC;

    vX(vZ vZ2, Block block, wb wb2, Location location, Material material, BlockData blockData) {
        location = location == null ? null : location.clone();
        this.dJx = vZ2;
        this.dJy = block;
        this.dJz = wb2;
        this.dJA = location;
        this.dJB = material;
        this.dJC = blockData;
    }

    public Location Ge() {
        return this.dJA == null ? null : this.dJA.clone();
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{vX.class, "kind;target;support;aimPoint;requiredItem;proposedData", "dJx", "dJy", "dJz", "dJA", "dJB", "dJC"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{vX.class, "kind;target;support;aimPoint;requiredItem;proposedData", "dJx", "dJy", "dJz", "dJA", "dJB", "dJC"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{vX.class, "kind;target;support;aimPoint;requiredItem;proposedData", "dJx", "dJy", "dJz", "dJA", "dJB", "dJC"}, this, object);
    }

    public vZ Ru() {
        return this.dJx;
    }

    public Block Gl() {
        return this.dJy;
    }

    public wb Rv() {
        return this.dJz;
    }

    public Material Go() {
        return this.dJB;
    }

    public BlockData Gg() {
        return this.dJC;
    }
}

