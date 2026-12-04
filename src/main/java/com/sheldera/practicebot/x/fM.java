/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.event.EventHandler
 *  org.bukkit.event.EventPriority
 *  org.bukkit.event.Listener
 *  org.bukkit.event.entity.EntityPickupItemEvent
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.fL;
import com.sheldera.practicebot.x.hz;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityPickupItemEvent;

class fM
implements Listener {
    fM(fL fL2) {
    }

    @EventHandler(priority=EventPriority.MONITOR)
    public void onEntityPickupItem(EntityPickupItemEvent entityPickupItemEvent) {
        if (entityPickupItemEvent.getItem() instanceof hz) {
            entityPickupItemEvent.setCancelled(true);
        }
    }
}

