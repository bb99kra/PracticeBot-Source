/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Material
 *  org.bukkit.block.data.BlockData
 *  org.bukkit.entity.Enderman
 *  org.bukkit.event.Event$Result
 *  org.bukkit.event.inventory.InventoryAction
 *  org.bukkit.event.inventory.InventoryType
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.material.MaterialData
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
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import org.bukkit.Material;
import org.bukkit.block.data.BlockData;
import org.bukkit.entity.Enderman;
import org.bukkit.event.Event;
import org.bukkit.event.inventory.InventoryAction;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.inventory.ItemStack;
import org.bukkit.material.MaterialData;

@Menu(mm="NPC Equipment", mn=InventoryType.HOPPER, mk={0, 5})
@MenuSlot(lX={0, 0}, my=Material.ENDER_PEARL, mv=1, mx="Place a block to hold here ->")
@MenuPattern(mr={0, 2}, ms={@MenuSlot(mz=120, mw={"BARRIER", "FIRE"}, mm="<4>Unused")}, value="xxx")
public class gS
extends InventoryMenuPage {
    @MenuSlot(lX={0, 1})
    private InventoryMenuSlot bfl;
    @InjectContext
    private NPC npc;

    private Material pz() {
        if (SpigotUtil.oG()) {
            BlockData blockData = ((Enderman)this.npc.jw()).getCarriedBlock();
            return blockData == null ? null : blockData.getMaterial();
        }
        MaterialData materialData = ((Enderman)this.npc.jw()).getCarriedMaterial();
        return materialData == null ? null : materialData.getItemType();
    }

    @Override
    public void a(MenuContext menuContext) {
        Material material = this.pz();
        if (material == null) {
            return;
        }
        this.bfl.c(new ItemStack(material, 1));
    }

    @ClickHandler(lX={0, 1}, lW={InventoryAction.PICKUP_ALL, InventoryAction.PLACE_ALL})
    public void c(InventoryMenuSlot inventoryMenuSlot, NexusInventoryClickEvent nexusInventoryClickEvent) {
        if (nexusInventoryClickEvent.getAction() == InventoryAction.PICKUP_ALL && nexusInventoryClickEvent.getCursor() != null) {
            nexusInventoryClickEvent.setResult(Event.Result.DENY);
            return;
        }
        if (!(nexusInventoryClickEvent.getAction() != InventoryAction.PLACE_ALL || nexusInventoryClickEvent.getCurrentItem() == null && nexusInventoryClickEvent.getCursor().getType().isBlock() && nexusInventoryClickEvent.mF().getAmount() <= 1)) {
            nexusInventoryClickEvent.setResult(Event.Result.DENY);
            return;
        }
        if (SpigotUtil.oG()) {
            ((Enderman)this.npc.jw()).setCarriedBlock(nexusInventoryClickEvent.getAction() == InventoryAction.PLACE_ALL ? nexusInventoryClickEvent.mG().getType().createBlockData() : null);
        } else {
            ((Enderman)this.npc.jw()).setCarriedMaterial(nexusInventoryClickEvent.getAction() == InventoryAction.PLACE_ALL ? nexusInventoryClickEvent.mG().getData() : null);
        }
    }
}

