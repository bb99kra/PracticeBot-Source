package com.sheldera.nexusnpc.core.trait;

import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.nexusnpc.api.util.Messaging;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Slime;

@TraitName("slimesize")
public class SlimeSize extends Trait {
   @Persist
   private int size = 3;

   public SlimeSize() {
      super($e$0);
   }

   public void describe(CommandSender var1) {
      Messaging.b(var1, $e$1, this.npc.jx(), this.size);
   }

   public int getSize() {
      return this.size;
   }

   @Override
   public void onSpawn() {
      if (this.npc.getCosmeticEntity() instanceof Slime) {
         ((Slime)this.npc.getCosmeticEntity()).setSize(this.size);
      }
   }

   public void setSize(int var1) {
      this.size = var1;
   }
}
