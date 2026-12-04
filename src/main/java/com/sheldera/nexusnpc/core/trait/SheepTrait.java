package com.sheldera.nexusnpc.core.trait;

import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import org.bukkit.DyeColor;
import org.bukkit.entity.Sheep;

@TraitName("sheeptrait")
public class SheepTrait extends Trait {
   @Persist("color")
   private DyeColor color = DyeColor.WHITE;
   @Persist("sheared")
   private boolean sheared = false;

   public SheepTrait() {
      super($e$0);
   }

   public DyeColor getColor() {
      return this.color;
   }

   public boolean isSheared() {
      return this.sheared;
   }

   @Override
   public void run() {
      if (this.npc.getCosmeticEntity() instanceof Sheep) {
         Sheep var1 = (Sheep)this.npc.getCosmeticEntity();
         var1.setSheared(this.sheared);
         var1.setColor(this.color);
      }
   }

   public void setColor(DyeColor var1) {
      this.color = var1;
   }

   public void setSheared(boolean var1) {
      this.sheared = var1;
   }

   public boolean toggleSheared() {
      return this.sheared = !this.sheared;
   }
}
