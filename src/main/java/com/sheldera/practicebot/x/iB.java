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
import com.sheldera.nexusnpc.api.gui.PercentageSlotHandler;
import com.sheldera.nexusnpc.core.trait.DropsTrait;
import com.sheldera.practicebot.x.iC;
import com.sheldera.practicebot.x.lp;
import com.sheldera.practicebot.x.nL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.bukkit.Material;
import org.bukkit.entity.HumanEntity;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

@Menu(mm="Add items for drops", mn=InventoryType.CHEST, mk={5, 9})
public class iB
extends InventoryMenuPage {
    private final Map<Integer, Double> bov = new HashMap<Integer, Double>();
    private Inventory QE;
    private DropsTrait bow;
    private static final /* synthetic */ String box;
    private static final /* synthetic */ String boy;
    private static final /* synthetic */ String boz;
    private static final /* synthetic */ String boA;
    private static final /* synthetic */ String boB;
    private static final /* synthetic */ String boC;

    private iB() {
        throw new UnsupportedOperationException();
    }

    public iB(DropsTrait dropsTrait) {
        this.bow = dropsTrait;
    }

    @Override
    public void a(MenuContext menuContext) {
        this.QE = menuContext.getInventory();
        int n2 = 0;
        for (int i2 = 1; i2 < 5; i2 += 2) {
            for (int i3 = 0; i3 < 9; ++i3) {
                int n4 = (i2 - 1) * 9 + i3;
                int n5 = 100;
                if (n2 < this.bow.drops.size()) {
                    iC iC2 = this.bow.drops.get(n2++);
                    n5 = (int)Math.floor(iC2.chance * 100.0);
                    this.bov.put(n4, iC2.chance);
                    menuContext.getInventory().setItem(n4, iC2.drop.clone());
                }
                InventoryMenuSlot inventoryMenuSlot = menuContext.K(i2 * 9 + i3);
                inventoryMenuSlot.a(new ItemStack(lp.c(box, boy)), boz + n5 + boA);
                inventoryMenuSlot.b(new PercentageSlotHandler(n3 -> {
                    if (this.bov.containsKey(n4)) {
                        this.bov.put(n4, (double)n3.intValue() / 100.0);
                    }
                    return boz + n3 + boA;
                }, n5));
            }
        }
    }

    @Override
    public void a(InventoryMenuSlot inventoryMenuSlot, InventoryClickEvent inventoryClickEvent) {
        if (inventoryMenuSlot.getCurrentItem() != null && inventoryMenuSlot.getCurrentItem().getType().name().equals(box)) {
            return;
        }
        inventoryClickEvent.setCancelled(false);
        if (inventoryClickEvent.getAction().name().contains(boB)) {
            this.bov.remove(inventoryClickEvent.getSlot());
        } else if (inventoryClickEvent.getAction().name().contains(boC)) {
            this.bov.putIfAbsent(inventoryClickEvent.getSlot(), 1.0);
        }
    }

    @Override
    public void a(HumanEntity humanEntity) {
        ArrayList<iC> arrayList = new ArrayList<iC>();
        for (int i2 = 0; i2 < 5; i2 += 2) {
            for (int i3 = 0; i3 < 9; ++i3) {
                int n2 = i2 * 9 + i3;
                ItemStack itemStack = this.QE.getItem(n2);
                if (itemStack == null || itemStack.getType() == Material.AIR) continue;
                arrayList.add(new iC(itemStack.clone(), this.bov.getOrDefault(n2, 1.0)));
            }
        }
        this.bow.drops = arrayList;
    }

    static {
        box = nL.h("km8nibdUhg==", -324870902);
        boy = nL.h("Nj8mpA==", 1527545105);
        boz = nL.h("CRuO+0Zhbo1Dd/uFxAsk", 936961160);
        boA = nL.h("EQ==", 656497591);
        boB = nL.h("80zFU9DG", -1695478117);
        boC = nL.h("BMlLXRs=", -2037906489);
    }
}

