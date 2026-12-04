package com.sheldera.practicebot.x;

import org.bukkit.Location;
import org.bukkit.entity.Player;

public interface uf {
   void cancelNavigation();

   ug getDefaultParameters();

   ug getLocalParameters();

   boolean isNavigating();

   void setTarget(Location var1);

   void setMaceGroundTarget(Player var1);

   boolean isMaceGroundTarget(Player var1);
}
