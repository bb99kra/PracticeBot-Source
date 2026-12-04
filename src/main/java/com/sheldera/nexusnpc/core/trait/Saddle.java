package com.sheldera.nexusnpc.core.trait;

import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.practicebot.x.lp;
import org.bukkit.entity.Pig;
import org.bukkit.entity.Steerable;

@TraitName("saddle")
public class Saddle extends Trait {
   @Persist("")
   private boolean saddle;
   private boolean steerable;
   private static boolean SUPPORT_STEERABLE = true;

   public Saddle() {
      super($e$0);
   }

   @Override
   public void onSpawn() {
      if (lp.g($e$1, $e$2).contains(this.npc.jw().getType())) {
         this.steerable = true;
         this.updateSaddleState();
      } else {
         this.steerable = false;
      }
   }

   public boolean toggle() {
      this.saddle = !this.saddle;
      if (this.steerable) {
         this.updateSaddleState();
      }

      return this.saddle;
   }

   @Override
   public String toString() {
      return $e$3 + this.saddle + $e$4;
   }

   private void updateSaddleState() {
      if (SUPPORT_STEERABLE) {
         try {
            ((Steerable)this.npc.jw()).setSaddle(this.saddle);
         } catch (Throwable var2) {
            SUPPORT_STEERABLE = false;
            ((Pig)this.npc.jw()).setSaddle(this.saddle);
         }
      } else {
         ((Pig)this.npc.jw()).setSaddle(this.saddle);
      }
   }

   public boolean useSaddle() {
      return this.saddle;
   }
}
