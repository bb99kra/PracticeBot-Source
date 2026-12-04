/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Player
 *  org.bukkit.event.EventHandler
 *  org.bukkit.event.EventPriority
 *  org.bukkit.event.Listener
 */
package com.sheldera.practicebot.npc.nexus;

import com.sheldera.nexusnpc.api.event.NPCDeathEvent;
import com.sheldera.nexusnpc.api.event.NPCSpawnEvent;
import com.sheldera.practicebot.PracticeBotPlugin;
import com.sheldera.practicebot.npc.nexus.NexusNpcBackend;
import com.sheldera.practicebot.x.uj;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;

final class NexusNpcEventBridge
implements Listener {
    private final NexusNpcBackend backend;
    private final PracticeBotPlugin plugin;

    NexusNpcEventBridge(PracticeBotPlugin practiceBotPlugin, NexusNpcBackend nexusNpcBackend) {
        this.plugin = practiceBotPlugin;
        this.backend = nexusNpcBackend;
    }

    @EventHandler(priority=EventPriority.MONITOR)
    public void onNpcDeath(NPCDeathEvent nPCDeathEvent) {
        Player player = nPCDeathEvent.ln().getEntity().getKiller();
        uj.a(this.plugin, this.backend.wrap(nPCDeathEvent.getNPC()), nPCDeathEvent.ln().getEntity().getLocation().clone(), player == null ? null : player.getUniqueId());
    }

    @EventHandler(priority=EventPriority.MONITOR, ignoreCancelled=true)
    public void onNpcSpawn(NPCSpawnEvent nPCSpawnEvent) {
        this.plugin.BE().o(this.backend.wrap(nPCSpawnEvent.getNPC()));
    }
}

