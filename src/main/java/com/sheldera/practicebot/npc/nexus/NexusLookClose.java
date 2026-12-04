package com.sheldera.practicebot.npc.nexus;

import com.sheldera.nexusnpc.core.trait.LookClose;
import com.sheldera.practicebot.x.uc;

final class NexusLookClose implements uc {
   private final LookClose delegate;

   NexusLookClose(LookClose var1) {
      this.delegate = var1;
   }

   @Override
   public void lookClose(boolean var1) {
      this.delegate.lookClose(var1);
   }

   @Override
   public void setRange(float var1) {
      this.delegate.setRange(var1);
   }

   @Override
   public void setRealisticLooking(boolean var1) {
      this.delegate.setRealisticLooking(var1);
   }

   @Override
   public void setRandomLook(boolean var1) {
      this.delegate.setRandomLook(var1);
   }
}
