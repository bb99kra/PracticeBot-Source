package com.sheldera.nexusnpc.api.ai;

import com.sheldera.nexusnpc.api.npc.NPC;
import org.bukkit.Location;

@FunctionalInterface
public interface NavigatorParameters$PathStrategyFactory {
   PathStrategy a(NPC var1, NavigatorParameters var2, Location var3);
}
