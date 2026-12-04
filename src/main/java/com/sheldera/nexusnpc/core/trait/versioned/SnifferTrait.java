package com.sheldera.nexusnpc.core.trait.versioned;

import com.sheldera.nexusnpc.api.command.Command;
import com.sheldera.nexusnpc.api.command.CommandContext;
import com.sheldera.nexusnpc.api.command.Flag;
import com.sheldera.nexusnpc.api.command.Requirements;
import com.sheldera.nexusnpc.api.command.exception.CommandUsageException;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.practicebot.x.kd;
import com.sheldera.practicebot.x.lc;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Sniffer;

@TraitName("sniffertrait")
public class SnifferTrait extends Trait {
   @Persist
   private kd state = null;

   public SnifferTrait() {
      super($e$0);
   }

   public kd getState() {
      return this.state;
   }

   @Override
   public void run() {
      if (this.npc.nv() && this.npc.getCosmeticEntity() instanceof Sniffer) {
         lc.setSnifferState(this.npc.getCosmeticEntity(), this.state);
      }
   }

   public void setState(kd var1) {
      this.state = var1;
   }

   @Command(
      km = {"npc"},
      kv = "sniffer (--state [state])",
      kn = "",
      ks = {"sniffer"},
      kr = 1,
      kq = 1,
      fO = "nexusnpc.npc.sniffer"
   )
   @Requirements(
      kQ = true,
      kP = true,
      kM = {EntityType.SNIFFER}
   )
   public static void sniffer(CommandContext var0, CommandSender var1, NPC var2, @Flag(kL = {"state"}) kd var3) {
      SnifferTrait var4 = var2.l(SnifferTrait.class);
      String var5 = "";
      if (var3 != null) {
         var4.setState(var3);
         var5 = var5 + ' ' + Messaging.c($e$1, var2.jx(), var3);
      }

      if (!var5.isEmpty()) {
         Messaging.a(var1, var5.trim());
      } else {
         throw new CommandUsageException();
      }
   }
}
