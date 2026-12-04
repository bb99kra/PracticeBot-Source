/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.HumanEntity
 *  org.bukkit.event.inventory.InventoryClickEvent
 *  org.bukkit.inventory.Inventory
 */
package com.sheldera.nexusnpc.api.gui;

import com.sheldera.nexusnpc.api.gui.InventoryMenuSlot;
import com.sheldera.nexusnpc.api.gui.MenuContext;
import org.bukkit.entity.HumanEntity;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.Inventory;

public abstract class InventoryMenuPage
implements Runnable {
    public Inventory q1(String string) {
        return null;
    }

    public abstract void a(MenuContext var1);

    public void a(InventoryMenuSlot inventoryMenuSlot, InventoryClickEvent inventoryClickEvent) {
    }

    public void a(HumanEntity humanEntity) {
    }

    @Override
    public void run() {
    }
}

