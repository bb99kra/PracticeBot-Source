/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  org.bukkit.Bukkit
 *  org.bukkit.entity.HumanEntity
 *  org.bukkit.event.inventory.InventoryType
 *  org.bukkit.inventory.Inventory
 */
package com.sheldera.nexusnpc.api.gui;

import com.google.common.collect.Lists;
import com.sheldera.nexusnpc.api.gui.InputMenus$Choice;
import com.sheldera.nexusnpc.api.gui.InputMenus$Choice$Type;
import com.sheldera.nexusnpc.api.gui.InventoryMenuPage;
import com.sheldera.nexusnpc.api.gui.InventoryMenuSlot;
import com.sheldera.nexusnpc.api.gui.Menu;
import com.sheldera.nexusnpc.api.gui.MenuContext;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import org.bukkit.Bukkit;
import org.bukkit.entity.HumanEntity;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.inventory.Inventory;

@Menu(mn=InventoryType.CHEST)
class InputMenus$ChoiceInputMenu<T>
extends InventoryMenuPage {
    private final Consumer<List<InputMenus$Choice<T>>> aBD;
    private final InputMenus$Choice<T>[] aBE;
    private final String title;
    private final InputMenus$Choice$Type aBF;

    public InputMenus$ChoiceInputMenu(String string, InputMenus$Choice$Type inputMenus$Choice$Type, Consumer<List<InputMenus$Choice<T>>> consumer, InputMenus$Choice<T>[] inputMenus$ChoiceArray) {
        this.title = string;
        this.aBD = consumer;
        this.aBE = inputMenus$ChoiceArray;
        this.aBF = inputMenus$Choice$Type;
    }

    @Override
    public Inventory q1(String string) {
        if (this.aBE.length <= 3) {
            return Bukkit.createInventory(null, (InventoryType)InventoryType.HOPPER, (String)this.title);
        }
        return Bukkit.createInventory(null, (int)Math.min(54, this.aBE.length / 5 * 9 + 9), (String)this.title);
    }

    @Override
    public void a(MenuContext menuContext) {
        for (int i2 = 0; i2 < this.aBE.length; ++i2) {
            InputMenus$Choice<T> inputMenus$Choice = this.aBE[i2];
            InventoryMenuSlot inventoryMenuSlot = menuContext.K(i2 * 2);
            inventoryMenuSlot.c(inputMenus$Choice.lZ());
            inventoryMenuSlot.b(nexusInventoryClickEvent -> {
                nexusInventoryClickEvent.setCancelled(true);
                boolean bl2 = !inputMenus$Choice.isActive();
                switch (this.aBF.ordinal()) {
                    case 1: {
                        inputMenus$Choice.z(bl2);
                        inventoryMenuSlot.c(inputMenus$Choice.lZ());
                        break;
                    }
                    case 0: {
                        for (int i2 = 0; i2 < this.aBE.length; ++i2) {
                            this.aBE[i2].z(false);
                        }
                        inputMenus$Choice.z(true);
                        menuContext.mq().mb();
                    }
                }
            });
        }
    }

    @Override
    public void a(HumanEntity humanEntity) {
        ArrayList arrayList = Lists.newArrayListWithExpectedSize((int)this.aBE.length);
        for (InputMenus$Choice<T> inputMenus$Choice : this.aBE) {
            if (!inputMenus$Choice.isActive()) continue;
            arrayList.add(inputMenus$Choice);
        }
        this.aBD.accept(arrayList);
    }
}

