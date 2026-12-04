package com.sheldera.practicebot.npc.nexus;

import com.sheldera.nexusnpc.core.trait.SkinTrait;
import com.sheldera.practicebot.x.uo;

final class NexusSkinTrait implements uo {
   private final SkinTrait delegate;

   NexusSkinTrait(SkinTrait var1) {
      this.delegate = var1;
   }

   @Override
   public void setFetchDefaultSkin(boolean var1) {
      this.delegate.setFetchDefaultSkin(var1);
   }

   @Override
   public void setShouldUpdateSkins(boolean var1) {
      this.delegate.setShouldUpdateSkins(var1);
   }

   @Override
   public void setSkinName(String var1) {
      this.delegate.setSkinName(var1);
   }

   @Override
   public void setSkinPersistent(String var1, String var2, String var3) {
      this.delegate.setSkinPersistent(var1, var2, var3);
   }
}
