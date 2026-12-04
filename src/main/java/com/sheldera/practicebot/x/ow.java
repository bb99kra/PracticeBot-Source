/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.papermc.paper.threadedregions.scheduler.ScheduledTask
 *  org.bukkit.entity.Player
 */
package com.sheldera.practicebot.x;

import io.papermc.paper.threadedregions.scheduler.ScheduledTask;
import org.bukkit.entity.Player;

final class ow {
    final Player cwX;
    volatile ScheduledTask aOf;

    ow(Player player) {
        this.cwX = player;
    }

    void cancel() {
        ScheduledTask scheduledTask = this.aOf;
        if (scheduledTask != null) {
            scheduledTask.cancel();
        }
    }

    boolean isActive() {
        ScheduledTask scheduledTask = this.aOf;
        return scheduledTask != null && !scheduledTask.isCancelled();
    }
}

