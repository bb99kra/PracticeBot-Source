/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.Container
 *  net.minecraft.world.inventory.AnvilMenu
 *  org.bukkit.Location
 *  org.bukkit.craftbukkit.inventory.CraftInventoryAnvil
 *  org.bukkit.inventory.Inventory
 *  org.bukkit.inventory.ItemStack
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.gui.ForwardingInventory;
import net.minecraft.world.Container;
import net.minecraft.world.inventory.AnvilMenu;
import org.bukkit.Location;
import org.bukkit.craftbukkit.inventory.CraftInventoryAnvil;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

public class mS
extends CraftInventoryAnvil
implements ForwardingInventory {
    private final Inventory bVP;

    public mS(Location location, Container container, Container container2, AnvilMenu anvilMenu, Inventory inventory) {
        super(location, container, container2);
        this.bVP = inventory;
    }

    @Override
    public Inventory getWrapped() {
        return this.bVP;
    }

    public void setItem(int n2, ItemStack itemStack) {
        super.setItem(n2, itemStack);
        this.bVP.setItem(n2, itemStack);
    }
}

