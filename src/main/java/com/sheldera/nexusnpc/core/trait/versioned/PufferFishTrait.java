package com.sheldera.nexusnpc.core.trait.versioned;

import com.sheldera.nexusnpc.api.command.Command;
import com.sheldera.nexusnpc.api.command.CommandContext;
import com.sheldera.nexusnpc.api.command.Flag;
import com.sheldera.nexusnpc.api.command.Requirements;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.nexusnpc.api.util.Messaging;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.EntityType;

@TraitName("pufferfishtrait")
public class PufferFishTrait extends Trait {
   @Persist
   private int puffState = 0;

   public PufferFishTrait() {
      super($e$0);
   }

   public int getPuffState() {
      return this.puffState;
   }

   public void setPuffState(int var1) {
      this.puffState = var1;
   }

   @Command(
      km = {"npc"},
      kv = "pufferfish (--state state)",
      kn = "",
      ks = {"pufferfish"},
      kr = 1,
      kq = 1,
      fO = "nexusnpc.npc.pufferfish"
   )
   @Requirements(
      kQ = true,
      kP = true,
      kS = {EntityType.PUFFERFISH}
   )
   public static void pufferfish(CommandContext var0, CommandSender var1, NPC var2, @Flag(kL = {"state"}) Integer var3) {
      PufferFishTrait var4 = var2.l(PufferFishTrait.class);
      String var5 = "";
      if (var3 != null) {
         var3 = Math.min(Math.max(var3, 0), 3);
         var4.setPuffState(var3);
         var5 = var5 + Messaging.c($e$1, var3);
      }

      if (!var5.isEmpty()) {
         Messaging.a(var1, var5);
      }
   }
}
