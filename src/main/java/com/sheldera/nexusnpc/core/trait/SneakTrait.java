package com.sheldera.nexusnpc.core.trait;

import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.practicebot.x.lc;

@TraitName("sneak")
public class SneakTrait extends Trait {
   @Persist
   private boolean sneaking;

   public SneakTrait() {
      super($e$0);
   }

   private void apply() {
      if (this.npc.nv()) {
         lc.setSneaking(this.npc.jw(), this.sneaking);
      }
   }

   public boolean isSneaking() {
      return this.sneaking;
   }

   @Override
   public void onAttach() {
      this.apply();
   }

   @Override
   public void onSpawn() {
      this.apply();
   }

   public void setSneaking(boolean var1) {
      this.sneaking = var1;
      this.apply();
   }
}
