package com.sheldera.nexusnpc.core.trait;

import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.practicebot.x.lc;

@TraitName("gravity")
public class Gravity extends Trait {
   @Persist("enabled")
   private boolean nogravity;

   public Gravity() {
      super($e$0);
   }

   private void applyImmediately() {
      if (this.nogravity && this.npc.jw() != null) {
         this.npc.jw().setVelocity(this.npc.jw().getVelocity().setY(0));
         lc.setNoGravity(this.npc.jw(), this.nogravity);
      }
   }

   public boolean hasGravity() {
      return !this.nogravity;
   }

   @Override
   public void onSpawn() {
      this.applyImmediately();
   }

   @Override
   public void run() {
      if (this.npc.nv()) {
         EntityPoseTrait var1 = this.npc.n(EntityPoseTrait.class);
         if (var1 != null && var1.isMovementLocked()) {
            lc.setNoGravity(this.npc.jw(), true);
         } else {
            lc.setNoGravity(this.npc.jw(), this.nogravity);
         }
      }
   }

   public void setHasGravity(boolean var1) {
      this.nogravity = !var1;
   }

   public boolean toggle() {
      this.nogravity = !this.nogravity;
      this.applyImmediately();
      return this.nogravity;
   }
}
