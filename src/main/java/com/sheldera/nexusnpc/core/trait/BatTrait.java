package com.sheldera.nexusnpc.core.trait;

import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import org.bukkit.entity.Bat;
import org.bukkit.entity.Entity;

@TraitName("battrait")
public class BatTrait extends Trait {
   @Persist
   private boolean awake;

   public BatTrait() {
      super($e$0);
   }

   public boolean isAwake() {
      return this.awake;
   }

   @Override
   public void run() {
      Entity var1 = this.npc.getCosmeticEntity();
      if (var1 instanceof Bat) {
         ((Bat)var1).setAwake(this.awake);
      }
   }

   public void setAwake(boolean var1) {
      this.awake = var1;
   }
}
