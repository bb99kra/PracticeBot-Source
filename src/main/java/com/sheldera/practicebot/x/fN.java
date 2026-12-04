/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.event.EventHandler
 *  org.bukkit.event.Listener
 *  org.bukkit.event.player.PlayerPickupItemEvent
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.fL;
import com.sheldera.practicebot.x.hz;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerPickupItemEvent;

class fN
implements Listener {
    fN(fL fL2) {
    }

    @EventHandler
    public void onPlayerPickupItemEvent(PlayerPickupItemEvent playerPickupItemEvent) {
        if (playerPickupItemEvent.getItem() instanceof hz) {
            playerPickupItemEvent.setCancelled(true);
        }
    }
}

