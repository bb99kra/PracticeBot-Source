/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  org.bukkit.entity.Entity
 *  org.bukkit.event.EventHandler
 *  org.bukkit.event.EventPriority
 *  org.bukkit.event.Listener
 *  org.bukkit.event.world.ChunkEvent
 *  org.bukkit.event.world.EntitiesLoadEvent
 *  org.bukkit.event.world.EntitiesUnloadEvent
 */
package com.sheldera.practicebot.x;

import com.google.common.collect.Lists;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.practicebot.x.fL;
import com.sheldera.practicebot.x.gh;
import java.util.ArrayList;
import org.bukkit.entity.Entity;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.world.ChunkEvent;
import org.bukkit.event.world.EntitiesLoadEvent;
import org.bukkit.event.world.EntitiesUnloadEvent;

class fO
implements Listener {
    final /* synthetic */ gh aPm;
    final /* synthetic */ fL aPn;

    /*
     * Ignored method signature, as it can't be verified against descriptor
     */
    fO(fL fL2, gh gh2) {
        this.aPm = gh2;
        this.aPn = fL2;
    }

    @EventHandler(priority=EventPriority.MONITOR, ignoreCancelled=true)
    public void onEntitiesLoad(EntitiesLoadEvent entitiesLoadEvent) {
        this.aPn.a((ChunkEvent)entitiesLoadEvent);
    }

    @EventHandler(priority=EventPriority.MONITOR, ignoreCancelled=true)
    public void onEntitiesUnload(EntitiesUnloadEvent entitiesUnloadEvent) {
        ArrayList arrayList = Lists.newArrayList(this.aPm.ii().a(entitiesUnloadEvent.getWorld(), new double[]{(double)(entitiesUnloadEvent.getChunk().getX() << 4) - 0.5, 0.0, (double)(entitiesUnloadEvent.getChunk().getZ() << 4) - 0.5}, new double[]{(double)(entitiesUnloadEvent.getChunk().getX() + 1 << 4) + 0.5, 256.0, (double)(entitiesUnloadEvent.getChunk().getZ() + 1 << 4) + 0.5}));
        for (Entity entity : entitiesUnloadEvent.getEntities()) {
            NPC nPC = this.aPm.il().e(entity);
            if (nPC == null || nPC.jw() == null || arrayList.contains(nPC)) continue;
            arrayList.add(nPC);
        }
        if (arrayList.isEmpty()) {
            return;
        }
        this.aPn.a((ChunkEvent)entitiesUnloadEvent, arrayList);
    }
}

