/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Player
 *  org.bukkit.event.EventHandler
 *  org.bukkit.event.EventPriority
 *  org.bukkit.event.Listener
 *  org.bukkit.event.player.PlayerTeleportEvent
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.PracticeBotPlugin;
import com.sheldera.practicebot.x.ud;
import com.sheldera.practicebot.x.uk;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerTeleportEvent;

public final class tB
implements Listener {
    private final PracticeBotPlugin dkU;

    public tB(PracticeBotPlugin practiceBotPlugin) {
        this.dkU = practiceBotPlugin;
    }

    @EventHandler(priority=EventPriority.MONITOR, ignoreCancelled=true)
    public void onPracticeBotTeleport(PlayerTeleportEvent playerTeleportEvent) {
        if (!this.dkU.Br() || this.dkU.BE() == null) {
            return;
        }
        Player player = playerTeleportEvent.getPlayer();
        if (!uk.Oa().f((Entity)player)) {
            return;
        }
        ud ud2 = uk.Oa().at((Entity)player);
        if (ud2 == null || !this.dkU.BE().e(ud2)) {
            return;
        }
        this.dkU.BE().n(ud2);
    }
}

