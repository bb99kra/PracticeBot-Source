package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.ai.event.CancelReason;
import com.sheldera.nexusnpc.api.astar.pathfinder.Path;

public interface hp {
   default void cancel() {
   }

   Path pJ();

   CancelReason pK();
}
