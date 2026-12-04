package com.sheldera.nexusnpc.core.trait.versioned;

import com.sheldera.nexusnpc.api.command.Command;
import com.sheldera.nexusnpc.api.command.CommandContext;
import com.sheldera.nexusnpc.api.command.Flag;
import com.sheldera.nexusnpc.api.command.exception.CommandUsageException;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import com.sheldera.practicebot.x.ka;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Boat;
import org.bukkit.entity.Boat.Type;

@TraitName("boattrait")
public class BoatTrait extends Trait {
   @Persist
   private Type type;

   public BoatTrait() {
      super($e$0);
   }

   @Command(
      km = {"npc"},
      kv = "boat --type [type]",
      kn = "",
      ks = {"boat"},
      kr = 1,
      kq = 1,
      fO = "nexusnpc.npc.boat"
   )
   public void boat(CommandContext var1, CommandSender var2, NPC var3, @Flag(kL = {"type"},kj = ka.class) String var4) {
      if (var4 == null) {
         throw new CommandUsageException();
      } else {
         Type var5 = Type.valueOf(var4);
         var3.l(BoatTrait.class).setType(var5);
         Messaging.b(var2, $e$1, var5);
      }
   }

   public Type getType() {
      return this.type;
   }

   @Override
   public void onSpawn() {
      int[] var1 = SpigotUtil.oE();
      if (var1[1] < 21) {
         if (this.npc.getCosmeticEntity() instanceof Boat && this.type != null) {
            ((Boat)this.npc.getCosmeticEntity()).setBoatType(this.type);
         }
      }
   }

   public void setType(Type var1) {
      this.type = var1;
      this.onSpawn();
   }
}
