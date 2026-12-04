package com.sheldera.nexusnpc.api.astar;

import com.sheldera.nexusnpc.api.astar.pathfinder.VectorNode;
import java.util.Objects;
import java.util.function.Supplier;

public class AStarMachine<N extends AStarNode, P extends Plan> {
   private Supplier<AStarStorage> atb;

   private AStarMachine(Supplier<AStarStorage> var1) {
      this.atb = var1;
   }

   private void a(AStarGoal<N> var1, N var2, N var3) {
      float var4 = var2.atf + var1.a(var2, var3);
      float var5 = var1.b(var3);
      var3.atf = var4;
      var3.atg = var5;
   }

   private AStarStorage a(AStarGoal<N> var1, N var2) {
      AStarStorage var3 = this.atb.get();
      var3.f(var2);
      var2.atf = var1.a(var2);
      var2.atg = 0.0F;
      return var3;
   }

   public AStarMachine$AStarState<N> b(AStarGoal<N> var1, N var2) {
      return new AStarMachine$AStarState<>(var1, (N)var2, this.a(var1, (N)var2));
   }

   public P a(AStarMachine$AStarState<N> var1) {
      return this.a(var1, -1);
   }

   public P a(AStarMachine$AStarState<N> var1, int var2) {
      return this.a(var1.ate, var1.atc, (N)var1.atd, var2);
   }

   private P a(AStarStorage var1, AStarGoal<N> var2, N var3, int var4) {
      Objects.requireNonNull(var2);
      Objects.requireNonNull(var3);
      int var6 = 0;

      do {
         AStarNode var5 = var1.jX();
         if (var5 == null) {
            return null;
         }

         if (var2.c(var5)) {
            return (P)var5.jS();
         }

         var1.e(var5);

         for (AStarNode var8 : var5.jT()) {
            this.a(var2, (N)var5, (N)var8);
            if (var1.g(var8)) {
               var1.f(var8);
               var8.ath = var5;
            }
         }
      } while (var4 < 0 || var6++ < var4);

      return null;
   }

   public P c(AStarGoal<N> var1, N var2) {
      return this.a(var1, (N)var2, -1);
   }

   public P a(AStarGoal<N> var1, N var2, int var3) {
      return this.a(this.a(var1, (N)var2), var1, (N)var2, var3);
   }

   public void i(Supplier<AStarStorage> var1) {
      this.atb = var1;
   }

   public static <N extends AStarNode, P extends Plan> AStarMachine<N, P> jP() {
      return j(SimpleAStarStorage.atu);
   }

   public static <N extends AStarNode, P extends Plan> AStarMachine<N, P> j(Supplier<AStarStorage> var0) {
      return new AStarMachine<>(var0);
   }

   public static <N extends VectorNode, P extends Plan> AStarMachine<N, P> jQ() {
      return j(PackedAStarStorage.atm);
   }
}
