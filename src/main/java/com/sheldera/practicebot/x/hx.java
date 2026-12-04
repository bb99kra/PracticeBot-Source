package com.sheldera.practicebot.x;

import org.bukkit.Location;
import org.bukkit.util.Vector;

public interface hx {
   Location getCurrentDestination();

   Iterable<Vector> getPath();

   void setPath();

   void stop();

   void update();
}
