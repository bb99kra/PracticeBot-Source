package com.sheldera.nexusnpc.api.astar;

public class AStarMachine$AStarState<T extends AStarNode> {
   final AStarGoal<T> atc;
   final T atd;
   final AStarStorage ate;

   AStarMachine$AStarState(AStarGoal<T> var1, T var2, AStarStorage var3) {
      this.atc = var1;
      this.atd = (T)var2;
      this.ate = var3;
   }

   public T jR() {
      return (T)this.ate.jR();
   }

   public boolean isEmpty() {
      return this.ate.jR() == null;
   }
}
