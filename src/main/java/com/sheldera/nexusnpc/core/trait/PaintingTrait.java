package com.sheldera.nexusnpc.core.trait;

import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import org.bukkit.Art;
import org.bukkit.entity.Painting;

@TraitName("paintingtrait")
public class PaintingTrait extends Trait {
   @Persist("art")
   private Art art;

   public PaintingTrait() {
      super($e$0);
   }

   @Override
   public void run() {
      if (this.npc.jw() instanceof Painting) {
         Painting var1 = (Painting)this.npc.jw();
         if (this.art != null) {
            var1.setArt(this.art);
         }
      }
   }

   public void setArt(Art var1) {
      this.art = var1;
   }
}
