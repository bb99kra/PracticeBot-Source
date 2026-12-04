package com.sheldera.nexusnpc.core.trait.versioned;

import com.sheldera.nexusnpc.api.command.Command;
import com.sheldera.nexusnpc.api.command.CommandContext;
import com.sheldera.nexusnpc.api.command.Requirements;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.nexusnpc.api.util.Messaging;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.SulfurCube;

@TraitName("sulfurcubetrait")
public class SulfurCubeTrait extends Trait {
   public SulfurCubeTrait() {
      super($e$0);
   }

   @Override
   public void run() {
      if (this.npc.getCosmeticEntity() instanceof SulfurCube) {
         SulfurCube var1 = (SulfurCube)this.npc.getCosmeticEntity();
      }
   }

   @Command(
      km = {"npc"},
      kv = "sulfurcube",
      kn = "",
      ks = {"sulfurcube"},
      kr = 1,
      kq = 1,
      fO = "nexusnpc.npc.sulfurcube"
   )
   @Requirements(
      kQ = true,
      kP = true,
      kM = {EntityType.SULFUR_CUBE}
   )
   public static void sulfurcube(CommandContext var0, CommandSender var1, NPC var2) {
      SulfurCubeTrait var3 = var2.l(SulfurCubeTrait.class);
      String var4 = "";
      if (!var4.isEmpty()) {
         Messaging.a(var1, var4);
      }
   }
}
