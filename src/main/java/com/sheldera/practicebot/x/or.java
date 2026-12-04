/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.papermc.paper.threadedregions.scheduler.ScheduledTask
 *  org.bukkit.entity.LivingEntity
 *  org.bukkit.entity.TextDisplay
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.os;
import io.papermc.paper.threadedregions.scheduler.ScheduledTask;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.TextDisplay;

final class or {
    final int cwo;
    final LivingEntity cwp;
    final TextDisplay cwq;
    final os cwr;
    volatile ScheduledTask aOf;
    long cws;
    String cwt;
    long cwu;
    boolean cwv;
    double cww = Double.NaN;
    double cwx = Double.NaN;
    long cwy;

    or(int n2, LivingEntity livingEntity, TextDisplay textDisplay, os os2) {
        this.cwo = n2;
        this.cwp = livingEntity;
        this.cwq = textDisplay;
        this.cwr = os2;
    }
}

