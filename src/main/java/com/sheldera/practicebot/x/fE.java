/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.inventory.Inventory
 *  org.bukkit.inventory.InventoryHolder
 */
package com.sheldera.practicebot.x;

import java.util.UUID;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;

final class fE
implements InventoryHolder {
    private Inventory QE;
    private final int amc;
    private final String shopName;
    private final UUID amd;

    fE(UUID uUID, String string, int n2) {
        this.amd = uUID;
        this.shopName = string;
        this.amc = n2;
    }

    public Inventory getInventory() {
        return this.QE;
    }

    int gB() {
        return this.amc;
    }

    String hC() {
        return this.shopName;
    }

    void a(Inventory inventory) {
        this.QE = inventory;
    }

    UUID gE() {
        return this.amd;
    }
}

