/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.inventory.ItemStack
 *  team.unnamed.mocha.runtime.value.Value
 */
package com.sheldera.practicebot.x;

import org.bukkit.inventory.ItemStack;
import team.unnamed.mocha.runtime.value.Value;

public class hI
implements Value {
    private final ItemStack bkp;

    public hI(ItemStack itemStack) {
        this.bkp = itemStack;
    }

    public ItemStack getItemStack() {
        return this.bkp;
    }
}

