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
import com.sheldera.practicebot.x.kb;
import com.sheldera.practicebot.x.lc;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Camel;
import org.bukkit.entity.EntityType;

@TraitName("cameltrait")
public class CamelTrait extends Trait {
   @Persist
   private kb pose;

   public CamelTrait() {
      super($e$0);
   }

   public kb getPose() {
      return this.pose;
   }

   @Override
   public void run() {
      if (this.pose != null && this.npc.nv() && this.npc.getCosmeticEntity() instanceof Camel) {
         lc.setCamelPose(this.npc.getCosmeticEntity(), this.pose);
      }
   }

   public void setPose(kb var1) {
      this.pose = var1;
   }

   @Command(
      km = {"npc"},
      kv = "camel (--pose pose)",
      kn = "",
      ks = {"camel"},
      kr = 1,
      kq = 1,
      fO = "nexusnpc.npc.camel"
   )
   @Requirements(
      kQ = true,
      kP = true,
      kM = {EntityType.CAMEL}
   )
   public static void camel(CommandContext var0, CommandSender var1, NPC var2, @Flag(kL = {"pose"}) kb var3) {
      CamelTrait var4 = var2.l(CamelTrait.class);
      String var5 = "";
      if (var3 != null) {
         var4.setPose(var3);
         var5 = var5 + Messaging.c($e$1, var3);
      }

      if (!var5.isEmpty()) {
         Messaging.a(var1, var5);
      }
   }
}
