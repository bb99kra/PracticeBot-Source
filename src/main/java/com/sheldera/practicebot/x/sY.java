/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.inventory.Inventory
 *  org.bukkit.inventory.InventoryHolder
 */
package com.sheldera.practicebot.x;

import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;

public class sY
implements InventoryHolder {
    private final String did;

    public sY(String string) {
        this.did = string;
    }

    public String LF() {
        return this.did;
    }

    public Inventory getInventory() {
        return null;
    }
}

