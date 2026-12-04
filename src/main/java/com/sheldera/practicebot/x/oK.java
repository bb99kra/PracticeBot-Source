/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.util.Vector
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.oL;
import com.sheldera.practicebot.x.pO;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.Location;
import org.bukkit.util.Vector;

final class oK {
    final long cyJ;
    final int cyK;
    final UUID cyL;
    final long cyM;
    private final pO cyN;
    private final long cyO;
    final long cyP;
    final Set<UUID> cyQ = ConcurrentHashMap.newKeySet();
    final Set<UUID> cyR = ConcurrentHashMap.newKeySet();
    final Set<UUID> cyS = ConcurrentHashMap.newKeySet();
    final Map<UUID, oL> cyT = new ConcurrentHashMap<UUID, oL>();
    volatile Location cyU;
    volatile Location cyV;
    volatile Vector cyW;
    volatile double cyX;
    volatile long cyY;
    volatile int cyZ;
    volatile boolean cza;
    volatile boolean czb;

    oK(long l2, int n2, UUID uUID, long l3, pO pO2, Location location, Location location2, Vector vector, long l4, long l5) {
        this.cyJ = l2;
        this.cyK = n2;
        this.cyL = uUID;
        this.cyM = l3;
        this.cyN = pO2;
        this.cyU = location.clone();
        this.cyV = location2.clone();
        this.cyW = vector == null ? new Vector() : vector.clone().setY(0.0);
        this.cyO = l4;
        this.cyP = l5;
    }
}

