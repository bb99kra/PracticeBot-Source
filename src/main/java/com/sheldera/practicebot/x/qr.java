/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Material
 *  org.bukkit.block.Block
 *  org.bukkit.block.data.BlockData
 *  org.bukkit.block.data.Waterlogged
 */
package com.sheldera.practicebot.x;

import java.util.concurrent.atomic.AtomicIntegerArray;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.block.data.BlockData;
import org.bukkit.block.data.Waterlogged;

public final class qr {
    private static final int cID = 0;
    private static final int cIE = 1;
    private static final int cIF = 2;
    private static final AtomicIntegerArray cIG = new AtomicIntegerArray(Material.values().length);

    private qr() {
    }

    public static boolean p(Block block) {
        if (block == null) {
            return false;
        }
        Material material = block.getType();
        return material == Material.WATER || material == Material.BUBBLE_COLUMN || qr.a(block, material);
    }

    public static boolean c(Block block) {
        if (block == null) {
            return false;
        }
        Material material = block.getType();
        return material == Material.WATER || material == Material.LAVA || material == Material.BUBBLE_COLUMN || qr.a(block, material);
    }

    private static boolean a(Block block, Material material) {
        int n2 = material.ordinal();
        int n3 = cIG.get(n2);
        if (n3 == 1) {
            return false;
        }
        BlockData blockData = block.getBlockData();
        if (!(blockData instanceof Waterlogged)) {
            if (n3 == 0) {
                cIG.compareAndSet(n2, 0, 1);
            }
            return false;
        }
        Waterlogged waterlogged = (Waterlogged)blockData;
        if (n3 == 0) {
            cIG.compareAndSet(n2, 0, 2);
        }
        return waterlogged.isWaterlogged();
    }
}

