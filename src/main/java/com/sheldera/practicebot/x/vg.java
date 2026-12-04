/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.papermc.paper.threadedregions.scheduler.ScheduledTask
 *  org.bukkit.Location
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.nN;
import com.sheldera.practicebot.x.uN;
import com.sheldera.practicebot.x.uP;
import com.sheldera.practicebot.x.uR;
import com.sheldera.practicebot.x.uX;
import com.sheldera.practicebot.x.uZ;
import com.sheldera.practicebot.x.un;
import com.sheldera.practicebot.x.va;
import com.sheldera.practicebot.x.vc;
import com.sheldera.practicebot.x.vd;
import com.sheldera.practicebot.x.vh;
import io.papermc.paper.threadedregions.scheduler.ScheduledTask;
import java.util.UUID;
import org.bukkit.Location;

final class vg {
    final UUID dBm;
    final String dBn;
    String key;
    String name;
    String abW;
    String skinName;
    nN cco;
    private boolean guiAllowed;
    boolean dqG;
    uR dqH;
    uN dqI;
    uP dqJ;
    long respawnDelayTicks;
    long warmupTicks;
    final int dBo;
    final Location dBp;
    String dBq;
    un dBr;
    boolean dBs;
    long dBt;
    boolean dBu;
    boolean dBv;
    Integer dBw;
    long dBx;
    Integer dBy;
    int dBz;
    boolean dBA = true;
    boolean PY;
    volatile ScheduledTask dBB;
    vd dBC;
    va dBD;
    uZ dBE;
    vc dBF;
    uX dBG;
    vh dBH;

    vg(UUID uUID, String string, String string2, String string3, String string4, String string5, nN nN2, boolean bl2, boolean bl3, uR uR2, uN uN2, uP uP2, long l2, long l3, int n2, Location location, String string6) {
        this.dBm = uUID;
        this.dBn = string;
        this.key = string2;
        this.name = string3;
        this.abW = string4;
        this.skinName = string5;
        this.cco = nN2;
        this.guiAllowed = bl2;
        this.dqG = bl3;
        this.dqH = uR2;
        this.dqI = uN2;
        this.dqJ = uP2;
        this.respawnDelayTicks = l2;
        this.warmupTicks = l3;
        this.dBo = n2;
        this.dBp = location;
        this.dBq = string6;
    }
}

