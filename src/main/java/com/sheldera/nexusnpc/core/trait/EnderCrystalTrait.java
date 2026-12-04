package com.sheldera.nexusnpc.core.trait;

import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import org.bukkit.entity.EnderCrystal;

@TraitName("endercrystaltrait")
public class EnderCrystalTrait extends Trait {
   @Persist
   private boolean showBase;
   private static boolean SUPPORT_SHOW_BOTTOM = true;

   public EnderCrystalTrait() {
      super($e$0);
   }

   public boolean isShowBase() {
      return this.showBase;
   }

   @Override
   public void onSpawn() {
      this.updateModifiers();
   }

   public void setShowBase(boolean var1) {
      this.showBase = var1;
      this.updateModifiers();
   }

   private void updateModifiers() {
      if (this.npc.getCosmeticEntity() instanceof EnderCrystal && SUPPORT_SHOW_BOTTOM) {
         EnderCrystal var1 = (EnderCrystal)this.npc.getCosmeticEntity();

         try {
            var1.setShowingBottom(this.showBase);
         } catch (NoSuchMethodError var3) {
            SUPPORT_SHOW_BOTTOM = false;
         }
      }
   }
}
