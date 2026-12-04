package com.sheldera.nexusnpc.api.ai.tree;

public interface Behavior {
   void reset();

   BehaviorStatus run();

   boolean shouldExecute();
}
