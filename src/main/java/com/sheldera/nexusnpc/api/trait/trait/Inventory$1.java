/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.LivingEntity
 *  org.bukkit.event.EventHandler
 *  org.bukkit.event.Listener
 *  org.bukkit.event.inventory.InventoryCloseEvent
 *  org.bukkit.inventory.InventoryHolder
 *  org.bukkit.inventory.ItemStack
 */
package com.sheldera.nexusnpc.api.trait.trait;

import com.sheldera.nexusnpc.api.trait.trait.Equipment;
import com.sheldera.nexusnpc.api.trait.trait.Equipment$EquipmentSlot;
import com.sheldera.nexusnpc.api.trait.trait.Inventory;
import com.sheldera.nexusnpc.api.util.SpigotUtil$InventoryViewAPI;
import java.util.Arrays;
import org.bukkit.entity.LivingEntity;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.inventory.ItemStack;

class Inventory$1
implements Listener {
    final /* synthetic */ Inventory aIn;

    Inventory$1(Inventory inventory) {
        this.aIn = inventory;
    }

    @EventHandler(ignoreCancelled=true)
    public void inventoryCloseEvent(InventoryCloseEvent inventoryCloseEvent) {
        int n2;
        if (!this.aIn.viewers.contains(new SpigotUtil$InventoryViewAPI(inventoryCloseEvent.getView()))) {
            return;
        }
        ItemStack[] itemStackArray = inventoryCloseEvent.getInventory().getContents();
        for (n2 = 0; n2 < this.aIn.contents.length; ++n2) {
            if (n2 >= itemStackArray.length) {
                this.aIn.contents[n2] = null;
                continue;
            }
            this.aIn.contents[n2] = itemStackArray[n2];
            if (n2 != 0 || !(Inventory.access$000(this.aIn).jw() instanceof LivingEntity)) continue;
            Inventory.access$100(this.aIn).l(Equipment.class).set(Equipment$EquipmentSlot.HAND, itemStackArray[n2]);
        }
        if (Inventory.access$200(this.aIn).jw() instanceof InventoryHolder) {
            if (Inventory.SUPPORT_GET_STORAGE_CONTENTS) {
                n2 = ((InventoryHolder)Inventory.access$300(this.aIn).jw()).getInventory().getStorageContents().length;
                ((InventoryHolder)Inventory.access$400(this.aIn).jw()).getInventory().setStorageContents(Arrays.copyOf(itemStackArray, n2));
            } else {
                n2 = ((InventoryHolder)Inventory.access$500(this.aIn).jw()).getInventory().getContents().length;
                ((InventoryHolder)Inventory.access$600(this.aIn).jw()).getInventory().setContents(Arrays.copyOf(itemStackArray, n2));
            }
        }
        this.aIn.viewers.remove(new SpigotUtil$InventoryViewAPI(inventoryCloseEvent.getView()));
    }
}

