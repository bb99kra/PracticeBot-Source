package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.ai.event.CancelReason;
import org.bukkit.util.Vector;

public interface ht {
   CancelReason getCancelReason();

   Iterable<Vector> getPath();

   void stop();

   boolean update();
}
