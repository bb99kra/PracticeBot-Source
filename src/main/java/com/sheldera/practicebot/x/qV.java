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

public class qV
implements InventoryHolder {
    private final int cMa;

    public qV(int n2) {
        this.cMa = n2;
    }

    public int Fq() {
        return this.cMa;
    }

    public Inventory getInventory() {
        return null;
    }
}

