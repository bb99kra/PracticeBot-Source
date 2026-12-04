package com.sheldera.nexusnpc.core.trait;

import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.practicebot.x.lc;
import org.bukkit.entity.Enderman;

@TraitName("endermantrait")
public class EndermanTrait extends Trait {
   @Persist("angry")
   private boolean angry;

   public EndermanTrait() {
      super($e$0);
   }

   public boolean isAngry() {
      return this.angry;
   }

   @Override
   public void run() {
      if (this.npc.getCosmeticEntity() instanceof Enderman) {
         Enderman var1 = (Enderman)this.npc.getCosmeticEntity();
         lc.setEndermanAngry(var1, this.angry);
      }
   }

   public boolean toggleAngry() {
      return this.angry = !this.angry;
   }
}
