package com.sheldera.nexusnpc.core.trait;

import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import org.bukkit.entity.Creeper;

@TraitName("powered")
public class Powered extends Trait {
   @Persist("")
   private boolean powered;

   public Powered() {
      super($e$0);
   }

   public boolean isPowered() {
      return this.powered;
   }

   @Override
   public void onSpawn() {
      if (this.npc.jw() instanceof Creeper) {
         ((Creeper)this.npc.jw()).setPowered(this.powered);
      }
   }

   public void setPowered(boolean var1) {
      this.powered = var1;
      this.onSpawn();
   }
}
