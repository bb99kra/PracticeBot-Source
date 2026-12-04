/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.inventory.Inventory
 *  org.bukkit.inventory.InventoryHolder
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.tp;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;

public class to
implements InventoryHolder {
    private final tp djO;

    public to() {
        this(tp.SPAWN);
    }

    public to(tp tp2) {
        this.djO = tp2 == null ? tp.SPAWN : tp2;
    }

    public boolean Nd() {
        return this.djO == tp.TRIM;
    }

    public Inventory getInventory() {
        return null;
    }
}

