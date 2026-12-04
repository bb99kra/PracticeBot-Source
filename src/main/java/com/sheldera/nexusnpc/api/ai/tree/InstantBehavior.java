package com.sheldera.nexusnpc.api.ai.tree;

public interface InstantBehavior extends Behavior {
   @Override
   default void reset() {
   }

   @Override
   default boolean shouldExecute() {
      return true;
   }
}
