/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.EnderCrystal
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.rF;
import com.sheldera.practicebot.x.rq;
import com.sheldera.practicebot.x.rr;
import com.sheldera.practicebot.x.rs;
import com.sheldera.practicebot.x.rt;
import com.sheldera.practicebot.x.rx;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.bukkit.entity.EnderCrystal;

final class rw {
    int tick = Integer.MIN_VALUE;
    final Map<rq, Double> cPX = new HashMap<rq, Double>();
    final Map<rr, List<EnderCrystal>> cPY = new HashMap<rr, List<EnderCrystal>>();
    final Map<rx, rF> cPZ = new HashMap<rx, rF>();
    final Map<rs, Integer> cQa = new HashMap<rs, Integer>();
    final Map<rt, Integer> cQb = new HashMap<rt, Integer>();

    private rw() {
    }
}

