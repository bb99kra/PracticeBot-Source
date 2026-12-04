/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Material
 *  org.bukkit.event.Event$Result
 *  org.bukkit.event.inventory.InventoryClickEvent
 *  org.bukkit.inventory.ItemFlag
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.inventory.meta.ItemMeta
 */
package com.sheldera.nexusnpc.api.gui;

import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.practicebot.x.nL;
import java.util.Arrays;
import org.bukkit.Material;
import org.bukkit.event.Event;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

public class NexusInventoryClickEvent
extends InventoryClickEvent {
    private final InventoryClickEvent aCJ;
    private final ItemStack aCK;
    private static final /* synthetic */ String aCL;

    public NexusInventoryClickEvent(InventoryClickEvent inventoryClickEvent, int n2) {
        super(inventoryClickEvent.getView(), inventoryClickEvent.getSlotType(), inventoryClickEvent.getSlot(), inventoryClickEvent.getClick(), inventoryClickEvent.getAction(), inventoryClickEvent.getHotbarButton());
        this.aCJ = inventoryClickEvent;
        this.aCK = this.a(inventoryClickEvent, n2);
    }

    public ItemStack getCurrentItem() {
        return this.aCJ.getCurrentItem() == null || this.aCJ.getCurrentItem().getType() == Material.AIR ? null : this.aCJ.getCurrentItem();
    }

    public ItemStack mE() {
        return this.aCJ.getCurrentItem() == null ? new ItemStack(Material.AIR, 0) : this.aCJ.getCurrentItem();
    }

    public ItemStack getCursor() {
        return this.aCJ.getCursor() == null || this.aCJ.getCursor().getType() == Material.AIR ? null : this.aCJ.getCursor();
    }

    public ItemStack mF() {
        return this.aCJ.getCursor() == null ? new ItemStack(Material.AIR, 0) : this.aCJ.getCursor();
    }

    public Event.Result getResult() {
        return this.aCJ.getResult();
    }

    private ItemStack a(InventoryClickEvent inventoryClickEvent, int n2) {
        ItemStack itemStack = inventoryClickEvent.getCurrentItem() == null || inventoryClickEvent.getCurrentItem().getType() == Material.AIR ? inventoryClickEvent.getCursor().clone() : inventoryClickEvent.getCurrentItem().clone();
        int n3 = inventoryClickEvent.getCurrentItem() == null || inventoryClickEvent.getCurrentItem().getType() == Material.AIR ? 0 : inventoryClickEvent.getCurrentItem().getAmount();
        switch (inventoryClickEvent.getAction()) {
            case PICKUP_ONE: {
                itemStack.setAmount(n3 - 1);
                break;
            }
            case PICKUP_SOME: {
                itemStack.setAmount(n3 - n2);
                break;
            }
            case PICKUP_HALF: {
                itemStack.setAmount((int)Math.floor((double)n3 / 2.0));
                break;
            }
            case PICKUP_ALL: {
                itemStack = null;
                break;
            }
            case PLACE_ALL: 
            case PLACE_SOME: {
                itemStack.setAmount(Math.min(n3 + inventoryClickEvent.getCursor().getAmount(), itemStack.getType().getMaxStackSize()));
                break;
            }
            case PLACE_ONE: {
                itemStack.setAmount(Math.min(n3 + 1, itemStack.getType().getMaxStackSize()));
                break;
            }
            default: {
                inventoryClickEvent.setCancelled(true);
                return null;
            }
        }
        return itemStack;
    }

    public ItemStack mG() {
        return this.aCK;
    }

    public ItemStack mH() {
        return this.aCK == null ? new ItemStack(Material.AIR, 0) : this.aCK;
    }

    public boolean isCancelled() {
        return this.aCJ.isCancelled();
    }

    public void setCancelled(boolean bl2) {
        this.aCJ.setCancelled(bl2);
    }

    public void setCurrentItem(ItemStack itemStack) {
        this.aCJ.setCurrentItem(itemStack);
    }

    public void r1(String string) {
        ItemMeta itemMeta = this.getCurrentItem().getItemMeta();
        itemMeta.addItemFlags(new ItemFlag[]{ItemFlag.HIDE_ATTRIBUTES});
        itemMeta.setLore(Arrays.asList(Messaging.H(string).split(aCL)));
        this.aCJ.getCurrentItem().setItemMeta(itemMeta);
    }

    public void setCursor(ItemStack itemStack) {
        this.aCJ.setCursor(itemStack);
    }

    public void setResult(Event.Result result) {
        this.aCJ.setResult(result);
    }

    static {
        aCL = nL.h("DA==", -153660823);
    }
}

