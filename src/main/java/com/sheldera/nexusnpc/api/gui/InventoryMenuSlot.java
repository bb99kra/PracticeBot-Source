/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  org.bukkit.ChatColor
 *  org.bukkit.Material
 *  org.bukkit.event.inventory.InventoryAction
 *  org.bukkit.inventory.Inventory
 *  org.bukkit.inventory.ItemFlag
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.inventory.meta.ItemMeta
 */
package com.sheldera.nexusnpc.api.gui;

import com.google.common.collect.Lists;
import com.sheldera.nexusnpc.api.gui.MenuContext;
import com.sheldera.nexusnpc.api.gui.MenuSlot;
import com.sheldera.nexusnpc.api.gui.NexusInventoryClickEvent;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.practicebot.x.nL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.EnumSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.function.Consumer;
import java.util.regex.Pattern;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.event.inventory.InventoryAction;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

public class InventoryMenuSlot {
    private Set<InventoryAction> aCv;
    private final List<Consumer<NexusInventoryClickEvent>> aCw = new ArrayList<Consumer<NexusInventoryClickEvent>>();
    private final int aCx;
    private final Inventory aCy;
    private static Pattern aCz;
    private static final /* synthetic */ String aCA;
    private static final /* synthetic */ String aCB;
    private static final /* synthetic */ String aCC;

    InventoryMenuSlot(MenuContext menuContext, int n2) {
        this.aCy = menuContext.getInventory();
        this.aCx = n2;
    }

    public void a(Consumer<NexusInventoryClickEvent> consumer) {
        this.aCw.add(consumer);
    }

    public void clear() {
        this.aCw.clear();
        this.aCv = null;
        this.c((ItemStack)null);
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        InventoryMenuSlot inventoryMenuSlot = (InventoryMenuSlot)object;
        return this.aCx == inventoryMenuSlot.aCx && Objects.equals(this.aCy, inventoryMenuSlot.aCy);
    }

    public List<Consumer<NexusInventoryClickEvent>> mh() {
        return this.aCw;
    }

    public ItemStack getCurrentItem() {
        return this.aCy.getItem(this.aCx);
    }

    public Collection<InventoryAction> mi() {
        return this.aCv;
    }

    public int hashCode() {
        int n2 = 31 + this.aCx;
        return 31 * n2 + (this.aCy == null ? 0 : this.aCy.hashCode());
    }

    void a(MenuSlot menuSlot) {
        ItemMeta itemMeta;
        ItemStack itemStack = null;
        if (menuSlot.mw().length > 1) {
            String string;
            itemMeta = null;
            String[] stringArray = menuSlot.mw();
            int n2 = stringArray.length;
            for (int i2 = 0; i2 < n2 && (itemMeta = Material.getMaterial((String)(string = stringArray[i2]))) == null; ++i2) {
            }
            itemStack = new ItemStack((Material)itemMeta, menuSlot.mv());
        } else if (menuSlot.my() != null) {
            itemStack = new ItemStack(menuSlot.my(), menuSlot.mv());
        }
        if (itemStack != null && (itemMeta = itemStack.getItemMeta()) != null) {
            itemMeta.addItemFlags(new ItemFlag[]{ItemFlag.HIDE_ATTRIBUTES});
            if (!menuSlot.mx().equals(aCA)) {
                itemMeta.setLore(Arrays.asList(Messaging.H(Messaging.ab(menuSlot.mx())).split(aCB)));
            }
            if (!menuSlot.mm().equals(aCA)) {
                itemMeta.setDisplayName(Messaging.H(Messaging.ab(menuSlot.mm())));
            }
            itemStack.setItemMeta(itemMeta);
        }
        this.aCy.setItem(this.aCx, itemStack);
    }

    void c(NexusInventoryClickEvent nexusInventoryClickEvent) {
        if (this.aCv == null && this.aCw.isEmpty() || this.aCv != null && !this.aCv.contains(nexusInventoryClickEvent.getAction())) {
            nexusInventoryClickEvent.setCancelled(true);
        }
        for (Consumer consumer : Lists.newArrayList(this.aCw)) {
            consumer.accept(nexusInventoryClickEvent);
        }
    }

    public void b(Consumer<NexusInventoryClickEvent> consumer) {
        this.aCw.clear();
        this.aCw.add(consumer);
    }

    public void setDescription(String string) {
        ItemStack itemStack = this.aCy.getItem(this.aCx);
        ItemMeta itemMeta = itemStack.getItemMeta();
        List<String> list = Messaging.I(string);
        itemMeta.setDisplayName(ChatColor.RESET + list.get(0));
        itemMeta.setLore(list.subList(1, list.size()));
        itemMeta.addItemFlags(new ItemFlag[]{ItemFlag.HIDE_ATTRIBUTES});
        itemStack.setItemMeta(itemMeta);
        this.aCy.setItem(this.aCx, itemStack);
    }

    public void d(Collection<InventoryAction> collection) {
        this.aCv = collection == null || collection.isEmpty() ? EnumSet.allOf(InventoryAction.class) : EnumSet.copyOf(collection);
    }

    public void c(ItemStack itemStack) {
        this.aCy.setItem(this.aCx, itemStack);
    }

    public void a(ItemStack itemStack, String string) {
        this.a(itemStack, string, null);
    }

    public void a(ItemStack itemStack, String string, String string2) {
        ItemMeta itemMeta = itemStack.getItemMeta();
        itemMeta.setDisplayName(ChatColor.RESET + Messaging.H(string));
        if (string2 != null) {
            itemMeta.setLore(Arrays.asList(aCz.split(Messaging.H(string2))));
        }
        itemMeta.addItemFlags(new ItemFlag[]{ItemFlag.HIDE_ATTRIBUTES});
        itemStack.setItemMeta(itemMeta);
        this.aCy.setItem(this.aCx, itemStack);
    }

    static {
        aCA = nL.h("wcQFk28=", 1772559956);
        aCB = nL.h("MT1/95rDCWKi", -1103727228);
        aCC = nL.h("7LZ6tqElXSBQ", 1633339915);
        aCz = Pattern.compile(aCC);
    }
}

