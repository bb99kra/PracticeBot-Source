package com.sheldera.nexusnpc.api.ai.tree;

import java.util.function.Consumer;

public class Callback implements Behavior {
   private final Consumer<BehaviorStatus> arY;
   private final Behavior arZ;

   private Callback(Behavior var1, Consumer<BehaviorStatus> var2) {
      this.arZ = var1;
      this.arY = var2;
   }

   @Override
   public void reset() {
      this.arZ.reset();
   }

   @Override
   public BehaviorStatus run() {
      BehaviorStatus var1 = this.arZ.run();
      switch (var1) {
         case FAILURE:
         case SUCCESS:
         case RESET_AND_REMOVE:
            this.arY.accept(var1);
         default:
            return var1;
      }
   }

   @Override
   public boolean shouldExecute() {
      return this.arZ.shouldExecute();
   }

   public static Callback a(Behavior var0, Consumer<BehaviorStatus> var1) {
      return new Callback(var0, var1);
   }
}
