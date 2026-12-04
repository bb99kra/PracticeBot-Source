/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.papermc.paper.threadedregions.scheduler.ScheduledTask
 *  org.bukkit.Location
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.ok;
import com.sheldera.practicebot.x.os;
import com.sheldera.practicebot.x.uH;
import io.papermc.paper.threadedregions.scheduler.ScheduledTask;
import java.util.UUID;
import org.bukkit.Location;

final class on {
    final UUID cvK;
    final uH cvL;
    final Location cvM;
    final UUID cvN;
    final String cvO;
    final ok cvP;
    final os cvQ;
    volatile UUID cvR;
    volatile Integer cvS;
    volatile UUID cvT;
    volatile Integer cvU;
    volatile ScheduledTask cvV;
    int cvW;
    ScheduledTask cvX;
    Integer cvY;
    int cvZ;

    on(UUID uUID, uH uH2, Location location, UUID uUID2, String string, ok ok2, os os2, UUID uUID3) {
        this.cvK = uUID;
        this.cvL = uH2;
        this.cvM = location;
        this.cvN = uUID2;
        this.cvO = string;
        this.cvP = ok2;
        this.cvQ = os2;
        this.cvR = uUID3;
    }
}

