/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.inventory.Inventory
 */
package com.sheldera.nexusnpc.api.gui;

import com.sheldera.nexusnpc.api.gui.InventoryMenu;
import com.sheldera.nexusnpc.api.gui.InventoryMenuSlot;
import com.sheldera.nexusnpc.api.util.Messaging;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.bukkit.inventory.Inventory;

public class MenuContext {
    private final Map<String, Object> aCF = new HashMap<String, Object>();
    private final Inventory aCG;
    private final InventoryMenu aCH;
    private final InventoryMenuSlot[] aCI;
    private String title;

    public MenuContext(InventoryMenu inventoryMenu, InventoryMenuSlot[] inventoryMenuSlotArray, Inventory inventory, String string) {
        this(inventoryMenu, inventoryMenuSlotArray, inventory, string, Collections.emptyMap());
    }

    public MenuContext(InventoryMenu inventoryMenu, InventoryMenuSlot[] inventoryMenuSlotArray, Inventory inventory, String string, Map<String, Object> map) {
        this.aCG = inventory;
        this.title = string;
        this.aCI = inventoryMenuSlotArray;
        this.aCH = inventoryMenu;
        this.aCF.putAll(map);
    }

    public void mo() {
        for (int i2 = 0; i2 < this.aCI.length; ++i2) {
            InventoryMenuSlot inventoryMenuSlot = this.aCI[i2];
            if (inventoryMenuSlot != null) {
                inventoryMenuSlot.clear();
            }
            this.aCI[i2] = null;
        }
    }

    public Map<String, Object> mp() {
        return this.aCF;
    }

    public Inventory getInventory() {
        return this.aCG;
    }

    public InventoryMenu mq() {
        return this.aCH;
    }

    public InventoryMenuSlot K(int n2) {
        if (this.aCI[n2] == null) {
            this.aCI[n2] = new InventoryMenuSlot(this, n2);
            return this.aCI[n2];
        }
        return this.aCI[n2];
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String string) {
        this.title = Messaging.H(string);
        this.aCH.r0(string);
    }
}

