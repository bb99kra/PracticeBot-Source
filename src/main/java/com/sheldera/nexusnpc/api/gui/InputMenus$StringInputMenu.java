/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Material
 *  org.bukkit.event.inventory.InventoryType
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.inventory.meta.ItemMeta
 */
package com.sheldera.nexusnpc.api.gui;

import com.sheldera.nexusnpc.api.gui.ClickHandler;
import com.sheldera.nexusnpc.api.gui.InventoryMenuPage;
import com.sheldera.nexusnpc.api.gui.InventoryMenuSlot;
import com.sheldera.nexusnpc.api.gui.Menu;
import com.sheldera.nexusnpc.api.gui.MenuContext;
import com.sheldera.nexusnpc.api.gui.MenuSlot;
import com.sheldera.nexusnpc.api.gui.NexusInventoryClickEvent;
import com.sheldera.practicebot.x.nL;
import java.util.function.Function;
import java.util.function.Supplier;
import org.bukkit.Material;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

@Menu(mn=InventoryType.ANVIL)
class InputMenus$StringInputMenu
extends InventoryMenuPage {
    private final Function<String, Boolean> aBG;
    private MenuContext aBH;
    @MenuSlot(lX={0, 0}, my=Material.PAPER, mv=1)
    private InventoryMenuSlot aBI;
    private final Supplier<String> aBJ;
    private final String aBK;
    private static final /* synthetic */ String aBL;
    private static final /* synthetic */ String aBM;

    public InputMenus$StringInputMenu(String string, Supplier<String> supplier, Function<String, Boolean> function) {
        this.aBK = string;
        this.aBJ = supplier;
        this.aBG = function;
    }

    @ClickHandler(lX={0, 0})
    public void a(InventoryMenuSlot inventoryMenuSlot, NexusInventoryClickEvent nexusInventoryClickEvent) {
        nexusInventoryClickEvent.setCancelled(true);
        this.aBH.mq().mb();
    }

    @Override
    public void a(MenuContext menuContext) {
        this.aBH = menuContext;
        menuContext.setTitle(this.aBK);
        ItemStack itemStack = this.aBI.getCurrentItem();
        ItemMeta itemMeta = itemStack.getItemMeta();
        String string = this.aBJ.get();
        itemMeta.setDisplayName(string == null ? aBL : string);
        itemStack.setItemMeta(itemMeta);
    }

    @ClickHandler(lX={0, 2})
    public void b(InventoryMenuSlot inventoryMenuSlot, NexusInventoryClickEvent nexusInventoryClickEvent) {
        String string;
        nexusInventoryClickEvent.setCancelled(true);
        String string2 = string = inventoryMenuSlot.getCurrentItem() != null && inventoryMenuSlot.getCurrentItem().getItemMeta() != null ? inventoryMenuSlot.getCurrentItem().getItemMeta().getDisplayName() : null;
        if (string != null && (string.isEmpty() || string.equalsIgnoreCase(aBL) || string.equalsIgnoreCase(aBM))) {
            string = null;
        }
        if (this.aBG.apply(string).booleanValue()) {
            this.aBH.mq().mb();
        }
    }

    static {
        aBL = nL.h("rmlxx4So+w==", -1070022700);
        aBM = nL.h("WIPCRA==", -1569705446);
    }
}

