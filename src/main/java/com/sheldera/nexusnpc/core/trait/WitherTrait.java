package com.sheldera.nexusnpc.core.trait;

import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.practicebot.x.lc;
import org.bukkit.entity.Wither;

@TraitName("withertrait")
public class WitherTrait extends Trait {
   @Persist("arrowshield")
   private Boolean arrowShield;
   @Persist("charged")
   private Boolean invulnerable;
   @Persist("invulnerableticks")
   private Integer invulnerableTicks;

   public WitherTrait() {
      super($e$0);
   }

   public Boolean blocksArrows() {
      return this.arrowShield;
   }

   public Integer getInvulnerableTicks() {
      return this.invulnerableTicks;
   }

   public boolean isInvulnerable() {
      if (this.invulnerable != null) {
         return this.invulnerable;
      } else {
         return this.invulnerableTicks != null ? this.invulnerableTicks > 0 : this.npc.nt();
      }
   }

   @Override
   public void run() {
      if (this.npc.getCosmeticEntity() instanceof Wither) {
         Wither var1 = (Wither)this.npc.getCosmeticEntity();
         if (this.invulnerable != null) {
            lc.a(var1, this.invulnerable ? 20 : 0);
         } else if (this.invulnerableTicks != null) {
            lc.a(var1, this.invulnerableTicks);
         } else {
            lc.a(var1, this.npc.nt() ? 20 : 0);
         }

         if (this.arrowShield != null) {
            this.npc.mU().a($e$1, this.arrowShield);
         } else {
            this.npc.mU().n0($e$1);
         }
      }
   }

   public void setBlocksArrows(boolean var1) {
      this.arrowShield = var1;
   }

   public void setInvulnerable(boolean var1) {
      this.invulnerable = var1;
   }

   public void setInvulnerableTicks(int var1) {
      this.invulnerableTicks = var1;
   }
}
