/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Material
 */
package com.sheldera.practicebot.x;

import org.bukkit.Material;

final class vp {
    private vp() {
    }

    static boolean a(boolean bl2, boolean bl3, boolean bl4, boolean bl5, boolean bl6, boolean bl7) {
        return bl2 || bl3 || bl4 || bl5 || bl6 || bl7;
    }

    static boolean ah(Material material) {
        return material == Material.WATER || material == Material.BUBBLE_COLUMN || material == Material.KELP || material == Material.KELP_PLANT || material == Material.SEAGRASS || material == Material.TALL_SEAGRASS;
    }
}

