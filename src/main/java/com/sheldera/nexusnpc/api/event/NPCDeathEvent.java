/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.event.HandlerList
 *  org.bukkit.event.entity.EntityDeathEvent
 *  org.bukkit.inventory.ItemStack
 */
package com.sheldera.nexusnpc.api.event;

import com.sheldera.nexusnpc.api.event.NPCEvent;
import com.sheldera.nexusnpc.api.npc.NPC;
import java.util.List;
import org.bukkit.event.HandlerList;
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.inventory.ItemStack;

public class NPCDeathEvent
extends NPCEvent {
    private final EntityDeathEvent azc;
    private static final HandlerList azd = new HandlerList();

    public NPCDeathEvent(NPC nPC, EntityDeathEvent entityDeathEvent) {
        super(nPC);
        this.azc = entityDeathEvent;
    }

    public int ll() {
        return this.azc.getDroppedExp();
    }

    public List<ItemStack> lm() {
        return this.azc.getDrops();
    }

    public EntityDeathEvent ln() {
        return this.azc;
    }

    public HandlerList getHandlers() {
        return azd;
    }

    public void J(int n2) {
        this.azc.setDroppedExp(n2);
    }

    public static HandlerList getHandlerList() {
        return azd;
    }
}

