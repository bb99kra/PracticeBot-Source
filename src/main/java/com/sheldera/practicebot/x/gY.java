/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Material
 *  org.bukkit.event.Event$Result
 *  org.bukkit.event.inventory.InventoryAction
 *  org.bukkit.event.inventory.InventoryType
 *  org.bukkit.inventory.ItemStack
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.gui.ClickHandler;
import com.sheldera.nexusnpc.api.gui.InjectContext;
import com.sheldera.nexusnpc.api.gui.InventoryMenuPage;
import com.sheldera.nexusnpc.api.gui.InventoryMenuSlot;
import com.sheldera.nexusnpc.api.gui.Menu;
import com.sheldera.nexusnpc.api.gui.MenuContext;
import com.sheldera.nexusnpc.api.gui.MenuPattern;
import com.sheldera.nexusnpc.api.gui.MenuSlot;
import com.sheldera.nexusnpc.api.gui.NexusInventoryClickEvent;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.core.trait.Saddle;
import org.bukkit.Material;
import org.bukkit.event.Event;
import org.bukkit.event.inventory.InventoryAction;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.inventory.ItemStack;

@Menu(mm="NPC Equipment", mn=InventoryType.HOPPER, mk={0, 5})
@MenuSlot(lX={0, 0}, my=Material.SADDLE, mv=1, mx="Place a saddle here ->")
@MenuPattern(mr={0, 2}, ms={@MenuSlot(mz=120, mw={"BARRIER", "FIRE"}, mm="<4>Unused")}, value="xxx")
public class gY
extends InventoryMenuPage {
    @InjectContext
    private NPC npc;
    @MenuSlot(lX={0, 1})
    private InventoryMenuSlot bfG;

    @Override
    public void a(MenuContext menuContext) {
        Saddle saddle = this.npc.l(Saddle.class);
        if (saddle.useSaddle()) {
            this.bfG.c(new ItemStack(Material.SADDLE, 1));
        }
    }

    @ClickHandler(lX={0, 1}, lW={InventoryAction.PICKUP_ALL, InventoryAction.PLACE_ALL})
    public void d(InventoryMenuSlot inventoryMenuSlot, NexusInventoryClickEvent nexusInventoryClickEvent) {
        if (nexusInventoryClickEvent.getAction() == InventoryAction.PICKUP_ALL && nexusInventoryClickEvent.getCursor() != null) {
            nexusInventoryClickEvent.setResult(Event.Result.DENY);
            return;
        }
        if (nexusInventoryClickEvent.getAction() == InventoryAction.PLACE_ALL && (nexusInventoryClickEvent.getCurrentItem() != null || nexusInventoryClickEvent.getCursor().getType() != Material.SADDLE)) {
            nexusInventoryClickEvent.setResult(Event.Result.DENY);
            return;
        }
        this.npc.l(Saddle.class).toggle();
    }
}

