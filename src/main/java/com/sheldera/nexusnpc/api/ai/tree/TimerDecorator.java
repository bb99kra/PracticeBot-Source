package com.sheldera.nexusnpc.api.ai.tree;

public class TimerDecorator implements Behavior {
   private final int asZ;
   private int ticks;
   private final Behavior ata;

   private TimerDecorator(Behavior var1, int var2) {
      this.asZ = var2;
      this.ata = var1;
   }

   @Override
   public void reset() {
      this.ticks = 0;
      this.ata.reset();
   }

   @Override
   public BehaviorStatus run() {
      return ++this.ticks >= this.asZ ? BehaviorStatus.FAILURE : this.ata.run();
   }

   @Override
   public boolean shouldExecute() {
      return this.ata.shouldExecute();
   }

   public static TimerDecorator b(Behavior var0, int var1) {
      return new TimerDecorator(var0, var1);
   }
}
