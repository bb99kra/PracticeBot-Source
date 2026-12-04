/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.scoreboard.Scoreboard
 *  org.bukkit.scoreboard.Team
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.oq;
import com.sheldera.practicebot.x.os;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.scoreboard.Scoreboard;
import org.bukkit.scoreboard.Team;

final class ou {
    final os cwH;
    final boolean cwI;
    final String cwJ;
    final Map<Scoreboard, Team> cwK = new IdentityHashMap<Scoreboard, Team>();
    final Map<UUID, Integer> cwL = new ConcurrentHashMap<UUID, Integer>();
    int cwM;

    ou(os os2, boolean bl2, int n2) {
        this.cwH = os2;
        this.cwI = bl2;
        this.cwJ = oq.de(os2.CX());
        this.cwM = n2;
    }
}

