package com.sheldera.nexusnpc.core.trait.versioned;

import com.sheldera.nexusnpc.api.command.Command;
import com.sheldera.nexusnpc.api.command.CommandContext;
import com.sheldera.nexusnpc.api.command.Requirements;
import com.sheldera.nexusnpc.api.command.exception.CommandUsageException;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.practicebot.x.lc;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.PolarBear;

@TraitName("polarbeartrait")
public class PolarBearTrait extends Trait {
   @Persist
   private boolean rearing;

   public PolarBearTrait() {
      super($e$0);
   }

   public boolean isRearing() {
      return this.rearing;
   }

   @Override
   public void run() {
      if (this.npc.nv() && this.npc.getCosmeticEntity() instanceof PolarBear) {
         lc.setPolarBearRearing(this.npc.getCosmeticEntity(), this.rearing);
      }
   }

   public void setRearing(boolean var1) {
      this.rearing = var1;
   }

   @Command(
      km = {"npc"},
      kv = "polarbear (-r)",
      kn = "",
      ks = {"polarbear"},
      kr = 1,
      kq = 1,
      ko = "r",
      fO = "nexusnpc.npc.polarbear"
   )
   @Requirements(
      kQ = true,
      kP = true,
      kM = {EntityType.POLAR_BEAR}
   )
   public static void polarbear(CommandContext var0, CommandSender var1, NPC var2) {
      PolarBearTrait var3 = var2.l(PolarBearTrait.class);
      String var4 = "";
      if (var0.a('r')) {
         var3.setRearing(!var3.isRearing());
         var4 = var4 + Messaging.c(var3.isRearing() ? $e$1 : $e$2, var2.jx());
      }

      if (!var4.isEmpty()) {
         Messaging.a(var1, var4);
      } else {
         throw new CommandUsageException();
      }
   }
}
