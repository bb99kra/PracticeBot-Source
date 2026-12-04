/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.IInventory
 *  net.minecraft.world.inventory.ContainerAnvil
 *  org.bukkit.Location
 *  org.bukkit.craftbukkit.v1_21_R7.inventory.CraftInventoryAnvil
 *  org.bukkit.inventory.Inventory
 *  org.bukkit.inventory.ItemStack
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.gui.ForwardingInventory;
import net.minecraft.world.IInventory;
import net.minecraft.world.inventory.ContainerAnvil;
import org.bukkit.Location;
import org.bukkit.craftbukkit.v1_21_R7.inventory.CraftInventoryAnvil;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

public class me
extends CraftInventoryAnvil
implements ForwardingInventory {
    private final Inventory bRD;

    public me(Location location, IInventory iInventory, IInventory iInventory2, ContainerAnvil containerAnvil, Inventory inventory) {
        super(location, iInventory, iInventory2);
        this.bRD = inventory;
    }

    @Override
    public Inventory getWrapped() {
        return this.bRD;
    }

    public void setItem(int n2, ItemStack itemStack) {
        super.setItem(n2, itemStack);
        this.bRD.setItem(n2, itemStack);
    }
}

