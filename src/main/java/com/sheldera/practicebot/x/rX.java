/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Material
 */
package com.sheldera.practicebot.x;

import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import org.bukkit.Material;

final class rX {
    int tick = Integer.MIN_VALUE;
    final Map<UUID, EnumMap<Material, Integer>> cTY = new HashMap<UUID, EnumMap<Material, Integer>>();
    final Map<UUID, EnumSet<Material>> cTZ = new HashMap<UUID, EnumSet<Material>>();

    private rX() {
    }
}

