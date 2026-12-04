/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  org.bukkit.inventory.Inventory
 *  org.bukkit.inventory.ItemStack
 */
package com.sheldera.practicebot.x;

import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.function.Consumer;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

public class kZ {
    private final ItemStack[] bzJ;
    private final Collection<Inventory> bzK;

    public kZ(Collection<Inventory> collection) {
        this.bzK = collection;
        int n2 = collection.stream().mapToInt(Inventory::getSize).sum();
        this.bzJ = new ItemStack[n2];
        this.refresh();
    }

    public kZ(Inventory ... inventoryArray) {
        this((Collection<Inventory>)ImmutableList.copyOf((Object[])inventoryArray));
    }

    public ItemStack[] rd() {
        return this.bzJ;
    }

    public void refresh() {
        int n2 = 0;
        for (Inventory inventory : this.bzK) {
            ItemStack[] itemStackArray = inventory.getContents();
            System.arraycopy(itemStackArray, 0, this.bzJ, n2, itemStackArray.length);
            n2 += itemStackArray.length;
        }
    }

    public void e(Consumer<ItemStack[]> consumer) {
        consumer.accept(this.bzJ);
        int n2 = 0;
        for (Inventory inventory : this.bzK) {
            ItemStack[] itemStackArray = new ItemStack[inventory.getSize()];
            System.arraycopy(this.bzJ, n2, itemStackArray, 0, itemStackArray.length);
            inventory.setContents(itemStackArray);
            n2 += itemStackArray.length;
        }
    }
}

