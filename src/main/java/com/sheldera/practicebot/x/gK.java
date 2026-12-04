/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.gui.InventoryMenuSlot;
import com.sheldera.nexusnpc.api.gui.MenuContext;
import com.sheldera.nexusnpc.api.gui.NexusInventoryClickEvent;
import com.sheldera.nexusnpc.api.npc.NPC;

class gK {
    final MenuContext beP;
    final NexusInventoryClickEvent beQ;
    final NPC beR;
    final InventoryMenuSlot beS;

    public gK(MenuContext menuContext, NPC nPC, InventoryMenuSlot inventoryMenuSlot, NexusInventoryClickEvent nexusInventoryClickEvent) {
        this.beP = menuContext;
        this.beR = nPC;
        this.beS = inventoryMenuSlot;
        this.beQ = nexusInventoryClickEvent;
    }
}

