package com.sheldera.nexusnpc.core.trait;

import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.nexusnpc.core.trait.versioned.CatTrait;
import com.sheldera.practicebot.x.lc;
import org.bukkit.entity.Ocelot;
import org.bukkit.entity.Ocelot.Type;

@TraitName("ocelotmodifiers")
public class OcelotModifiers extends Trait {
   @Persist("sitting")
   private boolean sitting;
   @Persist("type")
   private Type type = Type.WILD_OCELOT;
   private static boolean SUPPORTS_CAT_TYPE = true;

   public OcelotModifiers() {
      super($e$0);
   }

   private void migrateToCat() {
      this.npc.l(CatTrait.class).setSitting(this.sitting);
      this.npc.l(CatTrait.class).setType(this.type);
   }

   @Override
   public void onSpawn() {
      this.updateModifiers();
   }

   public void setSitting(boolean var1) {
      this.sitting = var1;
      this.updateModifiers();
   }

   public void setType(Type var1) {
      this.type = var1;
      this.updateModifiers();
   }

   public boolean supportsOcelotType() {
      return SUPPORTS_CAT_TYPE;
   }

   private void updateModifiers() {
      if (this.npc.getCosmeticEntity() instanceof Ocelot) {
         Ocelot var1 = (Ocelot)this.npc.getCosmeticEntity();
         lc.setSitting(var1, this.sitting);
         if (!SUPPORTS_CAT_TYPE) {
            this.migrateToCat();
         } else {
            try {
               var1.setCatType(this.type);
            } catch (UnsupportedOperationException var3) {
               this.migrateToCat();
               SUPPORTS_CAT_TYPE = false;
            }
         }
      }
   }
}
