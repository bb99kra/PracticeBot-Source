/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Player
 *  org.bukkit.inventory.InventoryHolder
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.trait.trait.Inventory;
import com.sheldera.practicebot.x.gU;
import org.bukkit.entity.Player;
import org.bukkit.inventory.InventoryHolder;

public class gX
implements gU {
    @Override
    public void k(Player player, NPC nPC) {
        nPC.l(Inventory.class);
        player.openInventory(((InventoryHolder)nPC.jw()).getInventory());
    }
}

