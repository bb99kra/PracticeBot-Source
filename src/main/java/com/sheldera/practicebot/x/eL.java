/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Player
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.practicebot.x.eM;
import java.util.HashMap;
import java.util.Map;
import org.bukkit.entity.Player;

final class eL {
    final eM OJ;
    int OK;
    final Map<String, Integer> OL = new HashMap<String, Integer>();
    final NPC npc;
    final Player OM;
    final Map<String, Integer> ON = new HashMap<String, Integer>();

    eL(NPC nPC, Player player, eM eM2) {
        this.npc = nPC;
        this.OM = player;
        this.OJ = eM2;
    }
}

