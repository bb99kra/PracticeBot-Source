/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.util.Vector
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.sB;
import com.sheldera.practicebot.x.sC;
import com.sheldera.practicebot.x.sD;
import com.sheldera.practicebot.x.se;
import com.sheldera.practicebot.x.sx;
import com.sheldera.practicebot.x.sy;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import org.bukkit.Location;
import org.bukkit.util.Vector;

final class sA {
    int tick = Integer.MIN_VALUE;
    final Map<sx, se> cXU = new HashMap<sx, se>();
    final Map<sD, Location> cXV = new HashMap<sD, Location>();
    final Map<sy, Optional<Location>> cXW = new HashMap<sy, Optional<Location>>();
    final Map<sC, Integer> cXX = new HashMap<sC, Integer>();
    final Map<sB, Optional<Vector>> cXY = new HashMap<sB, Optional<Vector>>();

    private sA() {
    }
}

