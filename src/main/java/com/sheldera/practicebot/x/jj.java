/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Material
 *  org.bukkit.entity.HumanEntity
 *  org.bukkit.inventory.ItemStack
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.gui.InventoryMenuPage;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.practicebot.x.jk;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.stream.Collectors;
import org.bukkit.Material;
import org.bukkit.entity.HumanEntity;
import org.bukkit.inventory.ItemStack;

public class jj {
    @Persist
    private double balance;
    @Persist
    List<ItemStack> inventory = new ArrayList<ItemStack>();
    @Persist
    private int inventorySizeLimit = -1;
    @Persist
    private boolean unlimited = true;

    public boolean aH(int n2) {
        return this.inventorySizeLimit == -1 || this.inventory.size() + n2 < this.inventorySizeLimit;
    }

    public InventoryMenuPage e(HumanEntity humanEntity) {
        return new jk(this);
    }

    public double rc() {
        return this.balance;
    }

    public ItemStack[] rd() {
        return this.inventory.toArray(new ItemStack[0]);
    }

    public int re() {
        return this.inventorySizeLimit;
    }

    public boolean rf() {
        return this.unlimited;
    }

    public void s(double d2) {
        if (this.rf()) {
            return;
        }
        this.balance = d2;
    }

    public void l(List<ItemStack> list) {
        this.inventory = list;
    }

    public void aI(int n2) {
        this.inventorySizeLimit = n2;
    }

    public void aq(boolean bl2) {
        this.unlimited = bl2;
    }

    public void e(Consumer<ItemStack[]> consumer) {
        this.a(consumer, 0);
    }

    public void a(Consumer<ItemStack[]> consumer, int n2) {
        if (this.rf()) {
            return;
        }
        ItemStack[] itemStackArray = this.inventory.toArray(new ItemStack[0]);
        consumer.accept(itemStackArray);
        this.inventory = Arrays.stream(itemStackArray).filter(itemStack -> itemStack != null && itemStack.getAmount() > 0 && itemStack.getType() != Material.AIR).collect(Collectors.toList());
    }
}

