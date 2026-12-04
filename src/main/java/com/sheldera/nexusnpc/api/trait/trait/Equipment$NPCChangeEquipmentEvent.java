/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.event.HandlerList
 *  org.bukkit.inventory.ItemStack
 */
package com.sheldera.nexusnpc.api.trait.trait;

import com.sheldera.nexusnpc.api.event.NPCEvent;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.trait.trait.Equipment$EquipmentSlot;
import org.bukkit.event.HandlerList;
import org.bukkit.inventory.ItemStack;

public class Equipment$NPCChangeEquipmentEvent
extends NPCEvent {
    private final Equipment$EquipmentSlot aIk;
    private final ItemStack aIl;
    private static final HandlerList aIm = new HandlerList();

    public Equipment$NPCChangeEquipmentEvent(NPC nPC, Equipment$EquipmentSlot equipment$EquipmentSlot, ItemStack itemStack) {
        super(nPC);
        this.aIk = equipment$EquipmentSlot;
        this.aIl = itemStack;
    }

    public HandlerList getHandlers() {
        return aIm;
    }

    public Equipment$EquipmentSlot oe() {
        return this.aIk;
    }

    public ItemStack of() {
        return this.aIl;
    }

    public static HandlerList getHandlerList() {
        return aIm;
    }
}

