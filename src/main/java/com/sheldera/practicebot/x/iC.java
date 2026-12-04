/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.inventory.ItemStack
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.persistence.Persist;
import org.bukkit.inventory.ItemStack;

public class iC {
    @Persist
    public double chance;
    @Persist
    public ItemStack drop;

    public iC() {
    }

    public iC(ItemStack itemStack, double d2) {
        this.drop = itemStack;
        this.chance = d2;
    }
}

