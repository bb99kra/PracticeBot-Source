/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 */
package com.sheldera.nexusnpc.api.ai;

import com.sheldera.nexusnpc.api.ai.NavigatorParameters;
import com.sheldera.nexusnpc.api.ai.PathStrategy;
import com.sheldera.nexusnpc.api.npc.NPC;
import org.bukkit.Location;

@FunctionalInterface
public interface NavigatorParameters$PathStrategyFactory {
    public PathStrategy a(NPC var1, NavigatorParameters var2, Location var3);
}

