package com.sheldera.nexusnpc.api.ai;

import com.sheldera.nexusnpc.api.ai.event.CancelReason;

public abstract class AbstractPathStrategy implements PathStrategy {
   private CancelReason cancelReason;
   private final TargetType type;

   public AbstractPathStrategy(TargetType var1) {
      this.type = var1;
   }

   @Override
   public void clearCancelReason() {
      this.cancelReason = null;
   }

   @Override
   public CancelReason getCancelReason() {
      return this.cancelReason;
   }

   @Override
   public TargetType getTargetType() {
      return this.type;
   }

   protected void setCancelReason(CancelReason var1) {
      this.cancelReason = var1;
   }
}
