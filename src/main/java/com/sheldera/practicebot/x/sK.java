/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Material
 *  org.bukkit.block.Block
 */
package com.sheldera.practicebot.x;

import org.bukkit.Material;
import org.bukkit.block.Block;

public final class sK {
    public boolean ab(Block block) {
        Material material = block.getType();
        return material == Material.WATER || material == Material.LAVA || material == Material.BUBBLE_COLUMN || block.isLiquid();
    }

    public boolean ac(Block block) {
        Material material = block.getType();
        return material == Material.LAVA || material == Material.FIRE || material == Material.SOUL_FIRE || material == Material.MAGMA_BLOCK || material == Material.CACTUS || material == Material.SWEET_BERRY_BUSH || material == Material.WITHER_ROSE || material == Material.POWDER_SNOW;
    }
}

