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
import org.bukkit.entity.Allay;
import org.bukkit.entity.EntityType;

@TraitName("allaytrait")
public class AllayTrait extends Trait {
   @Persist
   private boolean dancing = false;

   public AllayTrait() {
      super($e$0);
   }

   public boolean isDancing() {
      return this.dancing;
   }

   @Override
   public void run() {
      if (this.npc.nv() && this.npc.getCosmeticEntity() instanceof Allay) {
         lc.setAllayDancing(this.npc.getCosmeticEntity(), this.dancing);
      }
   }

   public void setDancing(boolean var1) {
      this.dancing = var1;
   }

   @Command(
      km = {"npc"},
      kv = "allay (-d(ancing))",
      kn = "",
      ks = {"allay"},
      kr = 1,
      kq = 1,
      ko = "d",
      fO = "nexusnpc.npc.allay"
   )
   @Requirements(
      kQ = true,
      kP = true,
      kM = {EntityType.ALLAY}
   )
   public static void allay(CommandContext var0, CommandSender var1, NPC var2) {
      AllayTrait var3 = var2.l(AllayTrait.class);
      String var4 = "";
      if (var0.a('d')) {
         var3.setDancing(!var3.isDancing());
         var4 = var4 + ' ' + (var3.isDancing() ? Messaging.c($e$1, var2.jx()) : Messaging.c($e$2, var2.jx()));
      }

      if (!var4.isEmpty()) {
         Messaging.a(var1, var4.trim());
      } else {
         throw new CommandUsageException();
      }
   }
}
