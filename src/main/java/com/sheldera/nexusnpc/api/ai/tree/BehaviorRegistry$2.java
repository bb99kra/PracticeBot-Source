package com.sheldera.nexusnpc.api.ai.tree;

import com.sheldera.nexusnpc.api.expr.ExpressionRegistry$ExpressionValue;

class BehaviorRegistry$2 implements Behavior {
   private String aro;
   private BehaviorSignals$SignalListener arp;
   private boolean arq;

   BehaviorRegistry$2(BehaviorRegistry var1, BehaviorRegistry$BehaviorContext var2, ExpressionRegistry$ExpressionValue var3) {
      this.arr = var2;
      this.ars = var3;
      this.aru = var1;
      this.arq = false;
   }

   @Override
   public void reset() {
      this.arq = false;
      if (this.arp != null && this.aro != null) {
         this.aru.aqt.b(this.arr.getNPC(), this.aro, this.arp);
         this.arp = null;
         this.aro = null;
      }
   }

   @Override
   public BehaviorStatus run() {
      if (this.arq) {
         this.aru.aqt.b(this.arr.getNPC(), this.aro, this.arp);
         this.arp = null;
         return BehaviorStatus.SUCCESS;
      } else {
         return BehaviorStatus.RUNNING;
      }
   }

   @Override
   public boolean shouldExecute() {
      this.aro = this.ars.d(this.arr.jF());
      this.arp = () -> this.arq = true;
      this.aru.aqt.a(this.arr.getNPC(), this.aro, this.arp);
      return true;
   }
}
