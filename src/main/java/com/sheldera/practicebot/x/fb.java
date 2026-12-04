/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.inventory.Inventory
 *  org.bukkit.inventory.InventoryHolder
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.fc;
import java.util.UUID;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;

final class fb
implements InventoryHolder {
    private Inventory QE;
    private final UUID QG;
    private final int QH;
    private final fc QI;
    private final UUID QJ;

    fb(UUID uUID, fc fc2, UUID uUID2, int n2) {
        this.QJ = uUID;
        this.QI = fc2;
        this.QG = uUID2;
        this.QH = Math.max(0, n2);
    }

    public Inventory getInventory() {
        return this.QE;
    }

    UUID gA() {
        return this.QG;
    }

    int gB() {
        return this.QH;
    }

    fc gC() {
        return this.QI;
    }

    void a(Inventory inventory) {
        this.QE = inventory;
    }

    UUID gE() {
        return this.QJ;
    }
}

