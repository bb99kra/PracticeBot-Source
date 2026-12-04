/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.gui;

import com.sheldera.nexusnpc.api.gui.InventoryMenuPage;
import com.sheldera.nexusnpc.api.gui.InventoryMenuSlot;

public class InventoryMenuTransition {
    private final InventoryMenuSlot aCD;
    private final Class<? extends InventoryMenuPage> aCE;

    public InventoryMenuTransition(InventoryMenuSlot inventoryMenuSlot, Class<? extends InventoryMenuPage> clazz) {
        this.aCD = inventoryMenuSlot;
        this.aCE = clazz;
    }

    Class<? extends InventoryMenuPage> a(InventoryMenuSlot inventoryMenuSlot) {
        return inventoryMenuSlot.equals(this.aCD) ? this.aCE : null;
    }

    public InventoryMenuSlot mj() {
        return this.aCD;
    }
}

