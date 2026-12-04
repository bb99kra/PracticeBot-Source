package com.sheldera.nexusnpc.core.trait;

import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import org.bukkit.entity.Rabbit;
import org.bukkit.entity.Rabbit.Type;

@TraitName("rabbittype")
public class RabbitType extends Trait {
   @Persist
   private Type type = Type.BROWN;

   public RabbitType() {
      super($e$0);
   }

   public Type getRabbitType() {
      return this.type;
   }

   @Override
   public void onSpawn() {
      if (this.npc.getCosmeticEntity() instanceof Rabbit) {
         ((Rabbit)this.npc.getCosmeticEntity()).setRabbitType(this.type);
      }
   }

   public void setType(Type var1) {
      this.type = var1;
      this.onSpawn();
   }
}
