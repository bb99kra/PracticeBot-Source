package com.sheldera.nexusnpc.api.ai;

import com.sheldera.nexusnpc.api.ai.event.CancelReason;
import org.bukkit.Location;
import org.bukkit.util.Vector;

public interface PathStrategy {
   void clearCancelReason();

   CancelReason getCancelReason();

   Location getCurrentDestination();

   Iterable<Vector> getPath();

   Location getTargetAsLocation();

   TargetType getTargetType();

   void stop();

   boolean update();
}
