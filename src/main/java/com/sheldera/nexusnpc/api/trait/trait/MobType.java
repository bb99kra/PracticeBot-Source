package com.sheldera.nexusnpc.api.trait.trait;

import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.nexusnpc.api.util.DataKey;
import org.bukkit.entity.EntityType;

@TraitName("type")
public class MobType extends Trait {
   private EntityType type = EntityType.PLAYER;

   public MobType() {
      super($e$0);
   }

   public EntityType getType() {
      return this.type;
   }

   @Override
   public void load(DataKey var1) {
      try {
         if (var1.getString("").equals($e$1)) {
            this.type = EntityType.ZOMBIFIED_PIGLIN;
         } else {
            this.type = EntityType.valueOf(var1.getString(""));
         }
      } catch (IllegalArgumentException var3) {
         this.type = EntityType.fromName(var1.getString(""));
      }

      if (this.type == null) {
         this.type = EntityType.PLAYER;
      }

      this.npc.c(this.type);
   }

   @Override
   public void onSpawn() {
      this.type = this.npc.jw().getType();
   }

   @Override
   public void save(DataKey var1) {
      var1.setString("", this.type.name());
   }

   public void setType(EntityType var1) {
      this.type = var1;
   }

   @Override
   public String toString() {
      return $e$2 + this.type + $e$3;
   }
}
