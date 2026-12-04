package com.sheldera.nexusnpc.api.astar;

public interface AStarGoal<T extends AStarNode> {
   float a(T var1, T var2);

   float a(T var1);

   float b(T var1);

   boolean c(T var1);
}
