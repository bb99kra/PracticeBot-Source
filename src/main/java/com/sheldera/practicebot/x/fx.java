/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Player
 *  org.bukkit.event.EventHandler
 *  org.bukkit.event.EventPriority
 *  org.bukkit.event.Listener
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.event.NPCSpawnEvent;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.NPC$Metadata;
import com.sheldera.nexusnpc.api.npc.NPC$NPCUpdate;
import com.sheldera.nexusnpc.api.trait.trait.Equipment;
import com.sheldera.nexusnpc.api.trait.trait.PlayerFilter;
import com.sheldera.nexusnpc.core.trait.SkinTrait;
import com.sheldera.practicebot.x.lc;
import com.sheldera.practicebot.x.lt;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;

final class fx
implements Listener {
    private volatile boolean enabled = true;

    fx() {
    }

    void fQ() {
        this.enabled = false;
    }

    int j(NPC nPC) {
        return nPC.mU().a(NPC$Metadata.RESPAWN_DELAY, -1);
    }

    @EventHandler(ignoreCancelled=true, priority=EventPriority.MONITOR)
    public void onSpawn(NPCSpawnEvent nPCSpawnEvent) {
        if (lt.e1(nPCSpawnEvent.getNPC())) {
            return;
        }
        this.b(nPCSpawnEvent.getNPC(), 1L);
        this.b(nPCSpawnEvent.getNPC(), 10L);
    }

    void k(NPC nPC) {
        this.b(nPC, 1L);
    }

    void a(NPC nPC, int n2) {
        if (n2 < 0) {
            nPC.mU().c(NPC$Metadata.RESPAWN_DELAY);
        } else {
            nPC.mU().c(NPC$Metadata.RESPAWN_DELAY, n2);
        }
    }

    private void b(NPC nPC, long l2) {
        if (!this.enabled || nPC == null || lt.e1(nPC) || !nPC.nv()) {
            return;
        }
        Entity entity = nPC.jw();
        if (entity == null) {
            return;
        }
        NexusCoreAPI.in().a(entity, () -> {
            PlayerFilter playerFilter;
            SkinTrait skinTrait;
            if (!this.enabled || !nPC.nv() || nPC.jw() != entity) {
                return;
            }
            Equipment equipment = nPC.n(Equipment.class);
            if (equipment != null) {
                equipment.onSpawn();
            }
            if ((skinTrait = nPC.n(SkinTrait.class)) != null) {
                skinTrait.onSpawn();
            }
            if ((playerFilter = nPC.n(PlayerFilter.class)) != null) {
                playerFilter.recalculate();
            }
            if (nPC.jw() instanceof Player) {
                lc.addOrRemoveFromPlayerList(nPC.jw(), nPC.nw() || nPC.nx());
            }
            nPC.b(NPC$NPCUpdate.PACKET);
        }, l2);
    }
}

