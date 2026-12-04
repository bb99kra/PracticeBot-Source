/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.inventory.Inventory
 *  org.bukkit.inventory.InventoryHolder
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.nN;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;

public class tk
implements InventoryHolder {
    private final nN djK;

    public tk(nN nN2) {
        this.djK = nN2 == null ? nN.NORMAL : nN2;
    }

    public nN tp() {
        return this.djK;
    }

    public Inventory getInventory() {
        return null;
    }
}

