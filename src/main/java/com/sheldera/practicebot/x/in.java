/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Material
 *  org.bukkit.entity.HumanEntity
 *  org.bukkit.event.inventory.InventoryClickEvent
 *  org.bukkit.event.inventory.InventoryType
 *  org.bukkit.inventory.Inventory
 *  org.bukkit.inventory.ItemStack
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.gui.InventoryMenuPage;
import com.sheldera.nexusnpc.api.gui.InventoryMenuSlot;
import com.sheldera.nexusnpc.api.gui.Menu;
import com.sheldera.nexusnpc.api.gui.MenuContext;
import com.sheldera.nexusnpc.core.trait.CommandTrait;
import java.util.ArrayList;
import org.bukkit.Material;
import org.bukkit.entity.HumanEntity;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

@Menu(mm="Drag items for requirements", mn=InventoryType.CHEST, mk={5, 9})
public class in
extends InventoryMenuPage {
    private int aEs = -1;
    private Inventory QE;
    private CommandTrait bnq;

    private in() {
        throw new UnsupportedOperationException();
    }

    public in(CommandTrait commandTrait) {
        this.bnq = commandTrait;
    }

    public in(CommandTrait commandTrait, int n2) {
        this.bnq = commandTrait;
        this.aEs = n2;
    }

    @Override
    public void a(MenuContext menuContext) {
        this.QE = menuContext.getInventory();
        if (this.aEs == -1) {
            for (ItemStack itemStack : this.bnq.itemRequirements) {
                this.QE.addItem(new ItemStack[]{itemStack.clone()});
            }
        } else {
            for (ItemStack itemStack : this.bnq.commands.get((Object)Integer.valueOf((int)this.aEs)).bnw) {
                this.QE.addItem(new ItemStack[]{itemStack.clone()});
            }
        }
    }

    @Override
    public void a(InventoryMenuSlot inventoryMenuSlot, InventoryClickEvent inventoryClickEvent) {
        inventoryClickEvent.setCancelled(false);
    }

    @Override
    public void a(HumanEntity humanEntity) {
        ArrayList<ItemStack> arrayList = new ArrayList<ItemStack>();
        for (ItemStack itemStack : this.QE.getContents()) {
            if (itemStack == null || itemStack.getType() == Material.AIR) continue;
            arrayList.add(itemStack);
        }
        if (this.aEs == -1) {
            this.bnq.itemRequirements.clear();
            this.bnq.itemRequirements.addAll(arrayList);
        } else {
            this.bnq.commands.get((Object)Integer.valueOf((int)this.aEs)).bnw.clear();
            this.bnq.commands.get((Object)Integer.valueOf((int)this.aEs)).bnw.addAll(arrayList);
        }
    }
}

